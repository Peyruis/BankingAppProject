package Service;

import DB_CONFIG.DataBaseConfig;
import ENUMS.AccType;
import ENUMS.AccountStatus;
import ENUMS.TransactionType;
import Exceptions.InsufficientBalanceException;
import Exceptions.InsufficientDepositInitialException;
import Interfaces.AccountRepository;
import Interfaces.AccountTypeRepository;
import Interfaces.TransactionRepository;
import Model.Account;
import Model.AccountType;
import Model.AccountType.*;
import Model.Transaction;
import Repository.AccountRepositoryImpl;
import Repository.AccountTypeRepositoryImpl;
import Session.Session;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import static ENUMS.AccType.AHORROS;
import static ENUMS.AccType.CORRIENTE;

public class AccountService {


    // Injection Dependency
    private final AccountRepository accountRepository;
    private final AccountTypeRepository accountTypeReposity;
    private final TransactionRepository transactionRepository;
    private static final Logger LOGGER = Logger.getLogger(AccountService.class.getName());


    public AccountService(AccountRepository repo, AccountTypeRepository accountTypeRepository, TransactionRepository transactionRepository) {
        this.accountRepository = repo;
        this.accountTypeReposity = accountTypeRepository;
        this.transactionRepository = transactionRepository;
    }

// CREATE ACCOUNT
    public Account createAccount(String type, BigDecimal amountFirst) {

        if (!Session.isLogged()) {
            throw new IllegalStateException("Debes iniciar sesión para crear una cuenta.");
        }

        var accType = AccType.valueOf(type);


        var user = Session.getCurrentUser();

        var account_type = accountTypeReposity
                .findByName(accType)
                .orElseThrow(() -> new IllegalStateException("Error valor no encontrado "));


        if (accType == AHORROS) {
            if (amountFirst.compareTo(new BigDecimal("50.00")) < 0) {
                throw new InsufficientDepositInitialException(amountFirst);
            }
        } else if (accType == CORRIENTE) {
            if (amountFirst.signum() < 0) {
                throw new IllegalArgumentException("No puedes empezar con saldo negativo");
            }
        }



        var acc = new Account(
                generateNumber(accType),
                user,
                account_type,
                amountFirst,
                AccountStatus.ACTIVE,
                LocalDateTime.now()
                );

        accountRepository.save(acc);

        return acc;
    }

    private String generateNumber(AccType type) {
        String prefix = (type == AHORROS) ? "SAV-" : "CUR-";
        // Genera un número aleatorio de 8 dígitos
        long number = (long) (Math.random() * 100_000_000L);
        return prefix + String.format("%08d", number);
    }



    // OPERATIONS BANKING

    public Account deposit(String account_number , BigDecimal amount) {

        checkSession();

        var transactionType = TransactionType.DEPOSIT;

        if(amount == null || amount.signum() <= 0)
            throw new IllegalArgumentException("monto insuficiente");


        var account = searchAccNum(account_number).orElseThrow(() -> new IllegalStateException("Error: Account not found"));




        try(var conn = DataBaseConfig.getConnectionDb()) {

            conn.setAutoCommit(false);
            try {


                account.deposit(amount);

                accountRepository.updateAccount(conn,account);



                var transaction = new Transaction(
                        null,
                        account,
                        amount,
                        transactionType,
                        "Deposito de " + amount,
                        LocalDateTime.now()
                );

                transactionRepository.save(conn,transaction);

                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }


        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE,"Error in the Transaction", ex);
            throw new RuntimeException(ex);
        }


        return account;
    }


    public Account retirar(String account_number, BigDecimal amount) {

        checkSession();

        var transactionType = TransactionType.WITHDRAWAL;

        if(amount == null || amount.signum() <= 0)
            throw new IllegalArgumentException("monto insuficiente");


        var account = searchAccNum(account_number).orElseThrow(() -> new IllegalStateException("No se encontro la cuenta bancaria"));


        try(var conn = DataBaseConfig.getConnectionDb()) {

            conn.setAutoCommit(false);
            try {

                account.withdraw(amount);

                accountRepository.updateAccount(conn,account);

                var transaction = new Transaction(
                        account,
                        null,
                        amount,
                        transactionType,
                        "Retiro de " + amount,
                        LocalDateTime.now()
                );

                transactionRepository.save(conn,transaction);

                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE,"Error in the Transaction", ex);
            throw new RuntimeException(ex);
        }

        return account;

    }



    public Optional<Account> searchAccNum(String accNum) {
        return accountRepository.findByAccountNumber(accNum);
    }

    private void checkSession() {
        if (!Session.isLogged())
            throw new IllegalStateException("Debes iniciar sesión");
    }


}
