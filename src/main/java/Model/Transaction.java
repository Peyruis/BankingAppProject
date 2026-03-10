package Model;

import ENUMS.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {

    private Long id;
    private Account from_account;
    private Account to_account;
    private BigDecimal amount;
    private TransactionType transactionType;
    private String description;
    private LocalDateTime created_at;


    public Transaction(Account from_account, Account to_account, BigDecimal amount, TransactionType transactionType, String description, LocalDateTime created_at) {
        this.id = null;
        this.from_account = from_account;
        this.to_account = to_account;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.created_at = created_at;
    }
    public TransactionType getType() {
        return this.transactionType;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }


    public Long getFrom_account_id() {
        return from_account != null ? from_account.getId() : null;
    }

    public Long getTo_account_id() {
        return to_account != null ? to_account.getId() : null;
    }


    public Account getFrom_account() {
        return from_account;
    }

    public Account getTo_account() {
        return to_account;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }
}
