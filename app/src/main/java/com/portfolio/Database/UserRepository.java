package com.portfolio.Database;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import com.portfolio.API;
import com.portfolio.Business;
import com.portfolio.Entities.*;

public class UserRepository {

//------------------------Check for a user by username, return TRUE if name exists, FALSE if no user of that name exists
    public static boolean checkExistingUsername(String username) {
        //Set-up the SQL query to be executed
        String sql = "SELECT username " +  
                    "FROM USERS " +  
                    "WHERE username = (?)";
        //Create a connection to the database and prepare the SQL statement
        try(Connection conn = ConnectionFactory.getAutoCommitConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);){
                //Now that we have the connection within the try-with-resources block, we can set the parameters for
                //  the prepared statement and execute it to CREATE a new Person Object from our Database and then RETURN it. 
                stmt.setString(1, username);
                ResultSet rs = stmt.executeQuery();
                return rs.next();
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }
    //-------------------------Add a User
    public static void addUser(String username, String password) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        //Create a connection to the database and prepare the SQL statement
        try(Connection conn = ConnectionFactory.getAutoCommitConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                //Now that we have the connection within the try-with-resources block, we can set the parameters for
                //  the prepared statement and execute it to insert the new user into the database
            stmt.setString(1,username);
            stmt.setString(2,password);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //-------------------------Check credentials
    //-----Takes a username and password and returns a boolean on if they attribute to a user.
    public static boolean checkCredentials(String username, String password){
        //-------Setup query-string to grab username and password to compare 
        String sql = "SELECT username, password FROM users WHERE username = (?)";
        //Setup Connection and prepared statement  in try-with-resources since both could throw SQLException
        try(Connection conn = ConnectionFactory.getAutoCommitConnection();
            //-------Plug SQL into prepared statement
            PreparedStatement stmt = conn.prepareStatement(sql)) {
                //-----------Set parameters  for the prepared statement as per usual
            stmt.setString(1, username);
            //-------Grab the executed query inside a ResultSet and extract the username and password from it
            ResultSet rs = stmt.executeQuery();
            String foundUsername = rs.getString(1);
            String foundPassword = rs.getString(2);
            //--------Use the extracted data to do the logic-check
            //---------We already know the username exists since thats what we queried the DB for, [Confirm this later,probably not 100% true]
            if(!password.equals(foundPassword)){
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    //-------------------------Get Current User
    //-----Takes a username and returns a User from the DB.
    public static User getUser(String username){
        //-------Setup query-string
        String sql = "SELECT username, password, FROM users WHERE username = (?)";
        String sql2 = "SELECT id from accounts WHERE user_name = (?)";

        //Setup Connection and prepared statements  in try-with-resources since each could throw an SQLException
        try(
            Connection conn = ConnectionFactory.getAutoCommitConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            PreparedStatement stmt2 = conn.prepareStatement(sql2)
            ){

                //-----------Set parameters for the prepared statement
                stmt.setString(1, username);
                //-------Grab the executed query inside a ResultSet and extract the username and password from it
                ResultSet rs = stmt.executeQuery();
                User returnUser = new User(rs.getString(1), rs.getString(2));


                //-----------Set parameters for the prepared statement
                stmt2.setString(1, username);
                //-------Grab the executed query inside a ResultSet and extract the accounts
                ResultSet rs2 = stmt2.executeQuery();
                List<Integer> returnAccounts = null;
                while(rs2.next()){
                    returnAccounts.add((int)rs2.getInt(1));
                }

                returnUser.setAccounts(returnAccounts);
                System.out.println(returnAccounts);
                return returnUser;
            
            } catch (Exception e) {
                e.printStackTrace();
                }
        return new User();            
    }


    //-------------------------Get Current Balance
    //-----Takes a username and returns a User.
    public static void executeBalanceUpdate(String username){
        //-------Setup query-string
        String sql = "SELECT balance FROM users WHERE username = (?)";
        //Setup Connection and prepared statement  in try-with-resources since both could throw SQLException
        try(Connection conn = ConnectionFactory.getAutoCommitConnection();
            //-------Plug SQL into prepared statement
            PreparedStatement stmt = conn.prepareStatement(sql)) {
                //-----------Set parameters  for the prepared statement as per usual
            stmt.setString(1, username);
            //-------Grab the executed query inside a ResultSet and extract the username and password from it
            ResultSet rs = stmt.executeQuery();
            API.currUser.setBalance(rs.getBigDecimal(1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //-----------------------Deposit

    public static void executeDeposit(String username, BigDecimal amount) {
        String sql = "UPDATE users SET balance = balance + (?) WHERE username = (?)";

        try (Connection conn = ConnectionFactory.getAutoCommitConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBigDecimal(1, amount);
            stmt.setString(2, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error depositing funds", e);
        }
    }

    //-------------------------Withdraw

    public static void executeWithdraw(String username, BigDecimal amount){
        String sql = "UPDATE users SET balance = balance - (?) WHERE username = (?)";

        try (Connection conn = ConnectionFactory.getAutoCommitConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBigDecimal(1, amount);
            stmt.setString(2, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error withdrawing funds", e);
        }
    }

    //------------------------Transfer

    public static void executeTransfer(String fromAccount, String toAccount,BigDecimal amount){
        //--First we set up the sql string statements as literals 
        String sqlTo = "UPDATE users SET balance = balance + (?) WHERE username = (?)";
        String sqlFrom = "UPDATE users SET balance = balance - (?) WHERE username = (?)";

        //We're going to be using two separate, sql statement built off a connection each, so they will be contained in their own try blocks 
        //  since we are now doing two operations and each could fail respectively
        try(
            Connection conn = ConnectionFactory.getManualConnection()){

                try(PreparedStatement stmt1 = conn.prepareStatement(sqlTo)) {
                    stmt1.setBigDecimal(1, amount);
                    stmt1.setString(2, toAccount);
                    stmt1.executeUpdate();
                } catch (Exception e) {
                    //If this operation fails, rollback
                    conn.rollback();
                    throw new SQLException("Withdrawing the money failed at the DB level");
                }

                try(PreparedStatement stmt2 = conn.prepareStatement(sqlFrom)) {
                    stmt2.setBigDecimal(1, amount);
                    stmt2.setString(2, fromAccount);
                    stmt2.executeUpdate();
                } catch (Exception e) {
                    //If this operation fails, rollback
                    conn.rollback();
                    throw new SQLException("Sending money failed at the DB level.");
                }
                //If these operations succeed, commit the changes to the DB.
                conn.commit();

        } catch(Exception e) {
                e.printStackTrace();
            }
    }

    //------------------------Create Account
    public static Boolean executeCreateAccount(String accountType){
        String sql = "INSERT INTO accounts (username,account_type) VALUES (?,?)";

        try (
            Connection conn = ConnectionFactory.getAutoCommitConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
            ) {
                stmt.setString(1, API.currUser.getUsername());
                stmt.setString(2,accountType);
                stmt.execute();
                return true;
            
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
