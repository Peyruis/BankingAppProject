package Model;

import ENUMS.AccountStatus;
import Exceptions.InsufficientBalanceException;
import Exceptions.MinimumWithdrawalException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Account {
    private Long id;
    private String accountNumber;
    private User user;
    private AccountType accountType;
    private BigDecimal balance;
    private AccountStatus status;
    private LocalDateTime created_at;


    // Amount Min
    private static final BigDecimal MIN_AMOUNT = new BigDecimal("10.00");


    // Create Account
    public Account(String accountNumber, User user,
                   AccountType accountType,
                   BigDecimal balance, AccountStatus status, LocalDateTime created_at) {
        this.accountNumber = accountNumber;
        this.user = user;
        this.accountType = accountType;
        this.balance = balance;
        this.status = status;
        this.created_at = created_at;
    }

    public void deposit(BigDecimal amount) {

        if(amount == null || amount.signum() <= 0)
            throw new IllegalArgumentException("Error el monto es negativo o nulo");


        balance = balance.add(amount);

    }
    public void withdraw(BigDecimal amount) {
        if(balance.compareTo(amount) < 0) {
            throw new InsufficientBalanceException(this.balance,amount);
        }

        if(MIN_AMOUNT.compareTo(amount) > 0) {
            throw new MinimumWithdrawalException(amount,MIN_AMOUNT);
        }

        this.balance = this.balance.subtract(amount);
    }



    public AccountType getAccountType() {
        return accountType;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }


    public User getUser() {
        return user;
    }



    public String getAccountNumber() {
        return accountNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", accountNumber='" + accountNumber + '\'' +
                ", user=" + user.getUsername() +
                ", accountType=" + accountType +
                ", balance=" + balance +
                ", status=" + status +
                ", created_at=" + created_at +
                '}';
    }
}
