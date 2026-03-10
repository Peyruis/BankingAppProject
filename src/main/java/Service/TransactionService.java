package Service;

import DB_CONFIG.DataBaseConfig;
import ENUMS.TransactionType;
import Exceptions.MinimumTransactionDepositException;
import Interfaces.AccountRepository;
import Interfaces.TransactionRepository;
import Interfaces.UserRepository;
import Model.Account;
import Model.Transaction;
import Session.Session;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import static ENUMS.TransactionType.TRANSFER;


public class TransactionService {


    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;


    private static final Logger LOGGER = Logger.getLogger(TransactionService.class.getName());

    private static final BigDecimal MIN_AMOUNT_TRANSFER = BigDecimal.valueOf(10.00);

    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }


    public List<Transaction> getTransactionListByAccount(Long accId) {
        return transactionRepository.findByAccountId(accId);
    }




    public void transfer(String from_account, String to_account, BigDecimal amount) {


        var transactionType = TRANSFER;


        if(amount.compareTo(MIN_AMOUNT_TRANSFER) < 0) {
            throw new MinimumTransactionDepositException(amount,MIN_AMOUNT_TRANSFER);
        }


        if (from_account.equals(to_account))
            throw new IllegalArgumentException("No puedes transferirte a ti mismo");

        if(amount.signum() <= 0)
            throw new IllegalArgumentException("Monto es negativo");


        var fromAcc =
                accountRepository
                .findByAccountNumber(from_account).orElseThrow(() -> new IllegalArgumentException("Cuenta origen no existe"));

        var toAcc =
                accountRepository
                .findByAccountNumber(to_account).orElseThrow(() -> new IllegalArgumentException("Cuenta de destino no existe"));






        try(var conn = DataBaseConfig.getConnectionDb()) {
            conn.setAutoCommit(false);

            try {

                fromAcc.withdraw(amount);
                toAcc.deposit(amount);

                accountRepository.updateAccount(conn,fromAcc);
                accountRepository.updateAccount(conn,toAcc);

                // Save Transaction
                Transaction transaction = new Transaction(
                        fromAcc,
                        toAcc,
                        amount,
                        transactionType,
                        "Transferencia de " + from_account + " a " + to_account,
                        LocalDateTime.now()
                );


                transactionRepository.save(conn,transaction);


                conn.commit();
            } catch (SQLException ex) {

                conn.rollback();
                throw new SQLException(ex);
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE,"Error Transaction", ex);

        }


    }




}
