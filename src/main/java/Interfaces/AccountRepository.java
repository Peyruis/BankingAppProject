package Interfaces;

import ENUMS.AccType;
import Model.Account;
import Model.AccountType;

import java.sql.Connection;
import java.util.Optional;

public interface AccountRepository extends Repository<Account>  {


    Optional<Account> findByAccountNumber(String numAcc);
    void updateAccount(Connection conn ,Account acc);



}
