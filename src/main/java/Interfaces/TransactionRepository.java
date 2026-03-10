package Interfaces;

import Model.Transaction;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends Repository<Transaction> {

    Optional<Transaction> findTransactionById(String transaction);
    Optional<Transaction> findByTransactionType(Transaction Type);
    void save(Connection conn,Transaction entity);
    List<Transaction> findByAccountId(Long accountId);
}
