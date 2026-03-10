package Model;

import ENUMS.AccType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountType {

    private Long id;
    private AccType name;
    private String description;
    private BigDecimal monthlyFee;
    private BigDecimal min_balance;
    private boolean allowsOverdraft;
    private boolean isActive;
    private LocalDateTime createdAt;


    public AccountType(Long id, AccType name, String description,
                       BigDecimal monthlyFee, BigDecimal min_balance,
                       boolean allowsOverdraft, boolean isActive,
                       LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.monthlyFee = monthlyFee;
        this.min_balance = min_balance;
        this.allowsOverdraft = allowsOverdraft;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AccType getName() {
        return name;
    }

    public void setName(AccType name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(BigDecimal monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public BigDecimal getMin_balance() {
        return min_balance;
    }

    public void setMin_balance(BigDecimal min_balance) {
        this.min_balance = min_balance;
    }

    public boolean isAllowsOverdraft() {
        return allowsOverdraft;
    }

    public void setAllowsOverdraft(boolean allowsOverdraft) {
        this.allowsOverdraft = allowsOverdraft;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
