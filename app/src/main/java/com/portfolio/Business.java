package com.portfolio;
import java.util.HashMap;
import java.util.Map;
import java.math.*;
import com.portfolio.Database.UserRepository;
import com.portfolio.Entities.User;

public class Business {

    //------------------------Register
        //-------------Call verifyRegistration in same-layer to verify registration
    public static Boolean registerUser(String username, String password) {
        //------If it resolves to true go through with adding user
        if(verifyRegistration(username)){
            UserRepository.addUser(username, password);
            System.out.println("Business Layer:User registered successfully.\n\n");
            return true;
        }
        return false;
    }
    
    //Method that will check DB for existing usernames matching user-input and return a boolean on if it found any
    private static Boolean verifyRegistration(String username) {
        if(UserRepository.checkExistingUsername(username)){
            System.out.println("Business Layer: User already exists");
            return false;
        }
            return true;
    }

    //------------------------Login
    public static User loginUser(String username) {
        //-----Create user to return to API layer for currUser
        User returnUser = UserRepository.getUser(username);
        return returnUser;
    }

    //-------------------------Check if the account exists & Password matches username
    public static boolean verifyLogin(String username, String password) {
        if(UserRepository.checkCredentials(username, password)){
            return true;
        }
        System.out.println("Business Layer:Invalid username or password.");
        return false;
    }

    //------------------------Deposit
    public static Boolean deposit(String username, BigDecimal amount){
        if(Business.verifyDeposit(amount)){
            UserRepository.executeDeposit(username,amount);
            System.out.println("Executed deposit");
            return true;
        }

        return false;
        
    }
    
    private static Boolean verifyDeposit(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO) <= 0  ){
            return false;
        }
        return true;
    }

    //------------------------Withdraw
    public static Boolean withdraw(String username, BigDecimal amount){
        if(Business.verifyWithdraw(amount)){
            UserRepository.executeWithdraw(username,amount);
            System.out.println("Succesfully executed withdraw");
            return true;
        }
        System.out.println("failed to execute withdraw");
        return false;
        
    }
    
    private static Boolean verifyWithdraw(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO) <= 0 || amount.compareTo(API.currUser.getBalance()) > 0){
            System.out.println("withdraw amount more than balance or lessthan or equal t zero");
            return false;

        }
        return true;
        
    }

    //------------------------Transfer
    private static Boolean verifyTransfer(String fromAccount, String toAccount, BigDecimal amount){

        if(amount.compareTo(BigDecimal.ZERO) <= 0 || amount.compareTo(API.currUser.getBalance()) > 0){
            System.out.println("Withdraw amount more than balance or less than or equal t zero");
            return false;
        }else {
            return true;
        }
        
    }

    public static Boolean transfer(String fromAccount, String toAccount, BigDecimal amount){
        if(Business.verifyTransfer(fromAccount, toAccount, amount)){
            UserRepository.executeTransfer(fromAccount,toAccount,amount);
            return true;
        }
        else{
            return false;
        }
    }
    
}
