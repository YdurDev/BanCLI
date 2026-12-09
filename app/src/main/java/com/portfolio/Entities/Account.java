package com.portfolio.Entities;

import java.math.BigDecimal;

public class Account {
    private int id;
    private String username;
    private BigDecimal balance;
    private String accountType;

    public Account(int id, String username, BigDecimal balance , String accountType) {
        this.id = id;
        this.username = username;
        this.balance = balance;
        this.accountType = accountType;
    }
    public Account(String username , String accountType) {
        this.username = username;
        this.accountType = accountType;
    }
    
    
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public BigDecimal getBalance() {
        return balance;
    }
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    
    
    
}
