package com.portfolio;
import java.util.*;
import java.math.*;

public class API {
    private final Scanner scn = new Scanner(System.in);
    public static String username;
    public static String password;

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
                System.out.println("Exiting...\n\n");
                break;
            }
            //------------------------Login
            else if(userIn.equalsIgnoreCase("l")||userIn.equalsIgnoreCase("login")){
                System.out.print("Username: ");
                username = scn.nextLine();
                System.out.print("Password: ");
                password = scn.nextLine();

                if(Business.loginUser(username, password)){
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
                            // while(true){
                            //     System.out.println("o~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~o\n" + "           Choose your action:");
                            //     System.out.println("[C]-Create Account \t[D]-Delete Account\n\t\t[Q]-Quit");
                            //     System.out.println("o~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~o\n");
                            //     String accInput = scn.nextLine();

                            //     if(accInput.equalsIgnoreCase("c")||accInput.equalsIgnoreCase("create")){
                                    
                            //     }
                            // }
                            System.out.println("WIP\n");
                        }
                        //------------------------Deposit
                        if(bankInput.equalsIgnoreCase("d")||bankInput.equalsIgnoreCase("deposit")){
                            System.out.print("Amount to deposit: \n");

                            BigDecimal amount = new BigDecimal(scn.nextLine());
                            if(Business.deposit(username,amount)){
                                System.out.println("Amount deposited:" + amount);
                            }else{
                                System.out.println("Failed to deposit:" + amount);
                            }
                            
                            
                        }

                        if(bankInput.equalsIgnoreCase("q")||bankInput.equalsIgnoreCase("quit")||bankInput.equalsIgnoreCase("exit")){
                            System.out.println("Exiting...\n\n");
                            break;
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
                    System.out.println("The new user has been registered  the DB!");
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