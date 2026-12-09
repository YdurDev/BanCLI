package com.portfolio;
import java.util.*;
import java.math.*;
import com.portfolio.Entities.*;

public class API {
    private final Scanner scn = new Scanner(System.in);
    public static User currUser;

    public API(){}

    public void login(){
        while (true) {

            //------------------------Main Menu
            System.out.println("o~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~o\n" + "  Welcome to BanCLI, Choose your action:");
            System.out.println("  [L] - Login [R] - Register [Q] - Quit");
            System.out.println("o~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~o");
            System.out.print(">>");
            String userIn = scn.nextLine();
            System.out.println(userIn);

            //------------------------Quit
            if(userIn.equalsIgnoreCase("q")||userIn.equalsIgnoreCase("quit")||userIn.equalsIgnoreCase("exit")){
                
                try {
                    System.out.println("Exiting...\n\n");
                    Thread.sleep(3000);
                    break;
                } catch (Exception e) {
                    throw new RuntimeException("Failed to exit");
                }
                
            }
            //------------------------Login
            else if(userIn.equalsIgnoreCase("l")||userIn.equalsIgnoreCase("login")){
                System.out.print("Username: ");
                String usernameInput = scn.nextLine();
                System.out.print("Password: ");
                String passwordInput = scn.nextLine();

                if(Business.login(usernameInput, passwordInput)){
                    System.out.println("Login successful.\n");
                    //------------------------Bank Operations
                    while(true){
                        System.out.println("o~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~o\n" + "           Choose your action:");
                        System.out.println("[A]-Accounts \t[D]-Deposit \t[W]-Withdraw\n\t[B]-Balance\t[T]-Transfer\n\t\t[Q]-Quit");
                        System.out.println("o~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~o");
                        System.out.print(">>");
                        String bankInput = scn.nextLine();
                        
                        //-------------------------Accounts Menu
                        if(bankInput.equalsIgnoreCase("a")||bankInput.equalsIgnoreCase("account")){
                            while(true){
                                System.out.println("o~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~o\n" + "           Choose your action:");
                                System.out.println("[V]-View Account(s) \t[C]-Create Account\n[D]-Delete Account\t[Q]-Quit");
                                System.out.println("o~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~o\n");
                                String accInput = scn.nextLine();

                                if(accInput.equalsIgnoreCase("v")||accInput.equalsIgnoreCase("view")){
                                    
                                    
                                }

                                if(accInput.equalsIgnoreCase("c")||accInput.equalsIgnoreCase("create")){
                                    System.out.print("Account type(Checking/Savings):");
                                    String accountType = scn.nextLine();
                                    Business.createAccount(accountType);
                                    System.out.println("Successfully created an account for " + currUser.getUsername() + "!");
                                }

                                if(accInput.equalsIgnoreCase("d")||accInput.equalsIgnoreCase("delete")){
                                    
                                }

                                if(accInput.equalsIgnoreCase("q")||accInput.equalsIgnoreCase("quit")){
                                    break;
                                }
                            }
                        }
                        //------------------------Deposit
                        if(bankInput.equalsIgnoreCase("d")||bankInput.equalsIgnoreCase("deposit")){
                            System.out.print("Amount to deposit: ");

                            BigDecimal amount = new BigDecimal(scn.nextLine());
                            if(Business.deposit(currUser.getUsername(),amount)){
                                System.out.println("Amount deposited:" + amount);
                            }else{
                                System.out.println("Failed to deposit:" + amount);
                            }
                        }


                        //------------------------Withdraw
                        if(bankInput.equalsIgnoreCase("w")||bankInput.equalsIgnoreCase("withdraw")){
                            System.out.print("Amount to withdraw: ");

                            BigDecimal amount = new BigDecimal(scn.nextLine());
                            if(Business.withdraw(currUser.getUsername(),amount)){
                                System.out.println("Amount withdrawn:" + amount+ "\n\n");
                            }else{
                                System.out.println("Failed to withdraw:" + amount+ "\n\n");
                            }
                        }

                        //------------------------Transfer
                        if(bankInput.equalsIgnoreCase("t") || bankInput.equalsIgnoreCase("transfer")){
                            System.out.print("Amount to transfer:");
                            BigDecimal amount = new BigDecimal(scn.nextLine());
                            System.out.print("Account to send to:");
                            String toAccount = scn.nextLine();
                            String fromAccount = currUser.getUsername();

                            if(Business.transfer(fromAccount,toAccount,amount)){
                                System.out.println("Successfully transferred $" + amount + " to " + toAccount + "\n\n");
                            }

                        }

                        //------------------------View-Balance
                        if(bankInput.equalsIgnoreCase("b") || bankInput.equalsIgnoreCase("balance")){
                            System.out.println("Your Balance is currently: $" + currUser.getBalance() + "\n\n");

                        }


                        if(bankInput.equalsIgnoreCase("q")||bankInput.equalsIgnoreCase("quit")||bankInput.equalsIgnoreCase("exit")){
                            try {
                                System.out.println("Exiting...\n\n");
                                Thread.sleep(3000);
                                break;
                            } catch (Exception e) {
                                throw new RuntimeException("Failed to exit");
                            }
                        }
                    }
                } else{
                    System.out.println("Login failed\n");
                    
                }
            }

            //------------------------Register
            else if(userIn.equalsIgnoreCase("r")||userIn.equalsIgnoreCase("register")){
                System.out.print("Username: ");
                String username = scn.nextLine();
                System.out.print("Password: ");
                String password = scn.nextLine();

                if(Business.registerUser(username, password)){
                    System.out.println("The new user has been registered  the DB!"+ "\n\n");
                } else{
                    System.out.println("Registration has failed.");
                }
                
            }
            //------------------------Test
            else if(userIn.equalsIgnoreCase("tst")){
                //System.out.println(Business.registeredUsers);
                
            }
            //------------------------Invalid Input
            else if(userIn.equalsIgnoreCase("tst")){
                //System.out.println(Business.registeredUsers);
            }
            else{
                System.out.println("System: Invalid input\n");
            }
        }
    }
    
}