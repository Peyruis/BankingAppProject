package Repository;

import DB_CONFIG.DataBaseConfig;
import ENUMS.TransactionType;
import Interfaces.AccountRepository;
import Interfaces.TransactionRepository;
import Model.Account;
import Model.Transaction;
import javafx.scene.chart.PieChart;

import java.sql.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TransactionRepositoryImpl implements TransactionRepository {


    private final AccountRepository accountRepository;

    public TransactionRepositoryImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    private static final Logger LOGGER = Logger.getLogger(AccountRepository.class.getName());

    private static final String INSERT_TRANSACTION = """
                    INSERT INTO transactions (from_account_id, to_account_id, amount, type, description, created_at) VALUES
                    (?,?,?,?,?,?);
            """;

    private static final String SELECT_TRANSACTION_BY_ID = """
                         SELECT id, from_account_id, to_account_id, amount, `type`, description, created_at
                         FROM transactions
                         WHERE from_account_id = ? OR to_account_id = ?
                         ORDER BY created_at DESC;
                                        

                           
            """;


    private Transaction mapTransaction(ResultSet rs) throws SQLException {

        var id = rs.getLong("id");

        var fromAccountId = rs.getLong("from_account_id");
        Account from_account = null;

        if(!rs.wasNull()) {
            from_account = accountRepository
                    .findById(fromAccountId)
                    .orElse(null);
        }


        var toAccountId = rs.getLong("to_account_id");
        Account to_account = null;

        if (!rs.wasNull()) {
            to_account = accountRepository
                    .findById(toAccountId)
                    .orElse(null);
        }

        var amount = rs.getBigDecimal("amount");
        var type = TransactionType.valueOf(rs.getString("type"));
        var description = rs.getString("description");
        var created_at = rs.getTimestamp("created_at").toLocalDateTime();

        Transaction transaction = new Transaction(
                from_account,
                to_account,
                amount,
                type,
                description,
                created_at
        );

        transaction.setId(id);

        return transaction;
    }


    @Override
    public Optional<Transaction> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public boolean exists(String entity) {
        return true;
    }

    @Override
    public void save(Transaction entity) {

    }

    @Override
    public void save(Connection conn, Transaction transaction) {
        try (var stmt = conn.prepareStatement(INSERT_TRANSACTION, Statement.RETURN_GENERATED_KEYS)) {

            if (transaction.getFrom_account_id() != null) {
                stmt.setLong(1, transaction.getFrom_account_id());
            } else {
                stmt.setNull(1, java.sql.Types.BIGINT);
            }

            if (transaction.getTo_account_id() != null) {
                stmt.setLong(2, transaction.getTo_account_id());
            } else {
                stmt.setNull(2, java.sql.Types.BIGINT);
            }

            stmt.setBigDecimal(3, transaction.getAmount());
            stmt.setString(4, transaction.getTransactionType().name());
            stmt.setString(5, transaction.getDescription());
            stmt.setTimestamp(6, Timestamp.valueOf(transaction.getCreated_at()));


            var exec = stmt.executeUpdate();

            if (exec > 0) {

                try (var rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        var key = rs.getLong(1);
                        transaction.setId(key);
                    }
                }

            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al guardar la transaccion", ex);
        }
    }

    @Override
    public List<Transaction> findByAccountId(Long accountId) {

        List<Transaction> transactions = new ArrayList<>();


        try (var conn = DataBaseConfig.getConnectionDb();
             var stmt = conn.prepareStatement(SELECT_TRANSACTION_BY_ID)) {

            stmt.setLong(1, accountId);
            stmt.setLong(2, accountId);

            try (var rs = stmt.executeQuery()) {

                while (rs.next()) {
                    transactions.add(mapTransaction(rs));
                }

            }


        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, ex.getMessage());
        }

        return transactions;
    }

    @Override
    public Optional<Transaction> findTransactionById(String transaction) {
        return Optional.empty();
    }

    @Override
    public Optional<Transaction> findByTransactionType(Transaction Type) {

        try (var conn = DataBaseConfig.getConnectionDb();
             var stmt = conn.prepareStatement("")) {

            try (var rs = stmt.executeQuery()) {

            }


        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al guardar la transaccion", ex);
        }


        return Optional.empty();
    }
}
