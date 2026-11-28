package com.portfolio.Entities;

import java.math.BigDecimal;

public class Account {
    private int id;
    private int userId;
    private BigDecimal balance;
    private String accountType;

    public Account(int id, int userId, BigDecimal balance , String accountType) {
        this.id = id;
        this.userId = userId;
        this.balance = balance;
        this.accountType = accountType;
    }
    public Account(int userId , String accountType) {
        this(0 ,userId, BigDecimal.ZERO ,accountType );
    }
    
}
