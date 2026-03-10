package BankingApp;


import Interfaces.AccountRepository;
import Interfaces.AccountTypeRepository;
import Interfaces.TransactionRepository;
import Interfaces.UserRepository;
import Repository.AccountRepositoryImpl;
import Repository.AccountTypeRepositoryImpl;
import Repository.TransactionRepositoryImpl;
import Repository.UserRepositoryImpl;
import Service.*;



public class AppContext {




    private static final UserRepository REPO_USER = new UserRepositoryImpl();
    private static final AccountTypeRepository REPO_ACCOUNT_TYPE = new AccountTypeRepositoryImpl();
    private static final AccountRepository REPO_ACCOUNT = new AccountRepositoryImpl(REPO_USER,REPO_ACCOUNT_TYPE);
    private static final TransactionRepository REPO_TRANSACTION = new TransactionRepositoryImpl(REPO_ACCOUNT);
    private static final AccountService ACCOUNT_SERVICE = new AccountService(REPO_ACCOUNT,REPO_ACCOUNT_TYPE,REPO_TRANSACTION);
    private static final AuthService AUTH_SERVICE = new AuthService(REPO_USER,REPO_ACCOUNT);
    private static final RegisterService REGISTER_SERVICE = new RegisterService(REPO_USER);
    private static final BankingService BANKING_SERVICE = new BankingService(REPO_USER);
    private static final TransactionService TRANSACTION_SERVICE = new TransactionService(REPO_ACCOUNT,REPO_TRANSACTION);


    private AppContext() {

    }


    public static AuthService getAuthService() {
        return AUTH_SERVICE;
    }

    public static RegisterService getRegisterService() {
        return REGISTER_SERVICE;
    }
    public static BankingService getBankingService() {return BANKING_SERVICE;}
    public static TransactionService getTransactionService() {return TRANSACTION_SERVICE;}

    public static AccountService getAccountService() {return ACCOUNT_SERVICE;}

}
