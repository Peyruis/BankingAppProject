package Repository;

import DB_CONFIG.DataBaseConfig;
import ENUMS.AccType;
import Interfaces.AccountTypeRepository;
import Interfaces.UserRepository;
import Model.AccountType;
import java.sql.Timestamp;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AccountTypeRepositoryImpl implements AccountTypeRepository {



    private static final Logger LOGGER = Logger.getLogger(AccountRepositoryImpl.class.getName());

    private static final String FIND_ACCOUNT_TYPE_ENUM = """
            SELECT t.id, t.name, t.description, t.monthly_fee, t.minimum_balance, t.allows_overdraft, t.is_active, t.created_at
            FROM account_type t
            WHERE t.name = ?
    """;

    private static final String FIND_BY_ID = """
            
            
            SELECT t.id, t.name, t.description, t.monthly_fee, t.minimum_balance, t.allows_overdraft, t.is_active, t.created_at
            FROM account_type t
            WHERE t.id = ?

            
            """;




    private AccountType mapAccountType(ResultSet rs) throws SQLException {

        var id = rs.getLong("id");

        String nameStr = rs.getString("name");
        AccType name;
        try {
            name =  AccType.valueOf(nameStr);
        }catch (IllegalArgumentException ex) {
            throw new SQLException("Invalid AccType: " + nameStr, ex);
        }

        var description = rs.getString("description");
        var monthlyFee = rs.getBigDecimal("monthly_fee");
        var min_balance = rs.getBigDecimal("minimum_balance");
        var allowsOverdraft = rs.getBoolean("allows_overdraft");
        var isActive = rs.getBoolean("is_active");
        var createdAt = rs.getTimestamp("created_at").toLocalDateTime();


        var acc_type = new AccountType(
                id,
                name,
                description,
                monthlyFee,
                min_balance,
                allowsOverdraft,
                isActive,
                createdAt
        );


        return acc_type;
    }


    @Override
    public Optional<AccountType> findByName(AccType acc) {

        try(var con = DataBaseConfig.getConnectionDb();
            var stmt = con.prepareStatement(FIND_ACCOUNT_TYPE_ENUM)) {
                stmt.setString(1,acc.name());

            try(var rs = stmt.executeQuery()) {

                if(rs.next()) {
                    return Optional.of(mapAccountType(rs));
                }

            }


        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE,"Error no se encontro el tipo de cuenta");
        }


        return Optional.empty();
    }


    @Override
    public Optional<AccountType> findById(Long id) {

        try(var con = DataBaseConfig.getConnectionDb();
            var stmt = con.prepareStatement(FIND_BY_ID)) {

            stmt.setLong(1,id);


            try(var rs = stmt.executeQuery()) {

                if(rs.next())
                    return Optional.of(mapAccountType(rs));

            }


        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE,"Error no se encontro el tipo de cuenta");
        }






        return Optional.empty();
    }

    @Override
    public boolean exists(String entity) {
        return false;
    }

    @Override
    public void save(AccountType entity) {

    }
}
