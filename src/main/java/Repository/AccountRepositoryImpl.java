package Repository;

import DB_CONFIG.DataBaseConfig;
import ENUMS.AccType;
import ENUMS.AccountStatus;
import Interfaces.AccountRepository;
import Interfaces.AccountTypeRepository;
import Interfaces.UserRepository;
import Model.Account;
import Model.AccountType;
import Model.User;

import java.sql.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AccountRepositoryImpl implements AccountRepository {
    private final UserRepository repository;
    private final AccountTypeRepository accountTypeRepository;

    private static final Logger LOGGER = Logger.getLogger(AccountRepository.class.getName());


    private static final String SELECT_NUM_ACCOUNT = """
                    SELECT a.id, a.account_number, a.user_id, a.account_type_id, a.balance, a.status, a.created_at, u.id AS user_id, u.username ,u.password_hash
                    FROM accounts a
                    INNER JOIN users u ON u.id = a.user_id
                    WHERE a.account_number = ?;
            """;

    public static final String INSERT_ACCOUNT = """ 
                    INSERT INTO accounts (account_number, user_id, account_type_id, balance, status, created_at) VALUES
                    (?,?,?,?,?,?);
                    
            """;

    private static final String EXISTS_BY_ACCOUNT_NUMBER = """
                    SELECT COUNT(*) 
                    FROM accounts a
                    WHERE a.account_number = ?;
            """;

    private static final String SELECT_BY_ID = """
            SELECT a.id, a.account_number, a.user_id, a.account_type_id, a.balance, a.status, a.created_at, u.id AS user_id, u.username ,u.password_hash
            FROM accounts a
            INNER JOIN users u ON u.id = a.user_id
            WHERE a.id = ?;
            """;


    private static final String UPDATE_ACCOUNT = """
            
            UPDATE accounts t
            SET t.balance = ?, t.status = ? 
            WHERE t.id = ?
            
            
            """;

    public AccountRepositoryImpl(UserRepository repository, AccountTypeRepository accountTypeRepository) {
        this.repository = repository;
        this.accountTypeRepository = accountTypeRepository;
    }


    private Account mapAccount(ResultSet rs) throws SQLException {
        var id = rs.getLong("id");
        var acc_num =  rs.getString("account_number");

        var user = repository.findById(rs.getLong("user_id")).get();
        var account_typeId = accountTypeRepository.findById(rs.getLong("account_type_id")).get();
        var balance = rs.getBigDecimal("balance");
        var status = AccountStatus.valueOf(rs.getString("status"));
        var created_at = rs.getTimestamp("created_at").toLocalDateTime();


        Account account = new Account(acc_num,user,account_typeId,balance,status,created_at);
        account.setId(id);

        return account;

    }



    @Override
    public Optional<Account> findByAccountNumber(String numAcc) {

        try (var conn = DataBaseConfig.getConnectionDb();
             var stmt = conn.prepareStatement(SELECT_NUM_ACCOUNT)) {

            stmt.setString(1, numAcc);

            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapAccount(rs));
                }
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al conectar ", ex);
        }



        return Optional.empty();
    }




    @Override
    public Optional<Account> findById(Long id) {
        try (var con = DataBaseConfig.getConnectionDb();
             var stmt = con.prepareStatement(SELECT_BY_ID)) {
            stmt.setLong(1, id);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapAccount(rs));
                }
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error no se encontro la cuenta con id :" + id, ex);
        }

        return Optional.empty();
    }

    @Override
    public boolean exists(String numAcc) {
        if (numAcc == null || numAcc.trim().isEmpty()) {
            return false;
        }


        try (var con = DataBaseConfig.getConnectionDb();
             var stmt = con.prepareStatement(EXISTS_BY_ACCOUNT_NUMBER)) {
            stmt.setString(1, numAcc);

            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {

                    return rs.getInt(1) > 0;

                }
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error no se encontro la cuenta : " + numAcc, ex);
        }
        return false;
    }

    @Override
    public void save(Account acc) {

        try (var con = DataBaseConfig.getConnectionDb();
             var stmt = con.prepareStatement(INSERT_ACCOUNT, Statement.RETURN_GENERATED_KEYS)) {


            stmt.setString(1,acc.getAccountNumber());
            stmt.setLong(2,acc.getUser().getId());
            stmt.setLong(3,acc.getAccountType().getId());
            stmt.setBigDecimal(4,acc.getBalance());
            stmt.setString(5,acc.getStatus().name());
            stmt.setTimestamp(6,Timestamp.valueOf(acc.getCreated_at()));


            var affect = stmt.executeUpdate();

            if(affect > 0) {

                try(var rs  = stmt.getGeneratedKeys()) {
                  if(rs.next()) {
                       var generateId = rs.getLong(1);
                       acc.setId(generateId);
                  }

                }
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error no se encontro la cuenta : " + acc.getId(), ex);
        }

    }



    public void updateAccount(Connection conn , Account acc) {

        try(var stmt = conn.prepareStatement(UPDATE_ACCOUNT)) {

            stmt.setBigDecimal(1,acc.getBalance());
            stmt.setString(2,acc.getStatus().name());
            stmt.setLong(3,acc.getId());

            stmt.executeUpdate();


        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error no se encontro la cuenta : " + acc.getAccountNumber(), ex);
        }


    }


}
