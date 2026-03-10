package Service;

import ENUMS.TransactionType;
import Interfaces.UserRepository;
import Model.Account;
import Model.Transaction;
import Model.User;
import Repository.UserRepositoryImpl;

public class BankingService {


    private final UserRepository repo;


    public BankingService(UserRepository userRepository) {
        this.repo = userRepository;
    }



    private boolean validateAmount(double amount) {
        if (amount <= 0)
            return false;
        return true;

    }



}
