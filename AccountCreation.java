/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.accountcreation;

/**
 *
 * @author PC
 */
import java.util.Scanner;
public class AccountCreation {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();
        System.out.print("Enter your last Name:");
        String lastName = input.nextLine();
        System.out.print("Enter your username:");
        String username = input.nextLine();
        usernameValidation(username);
        System.out.print("Enter your password:");
        String password = input.nextLine();
        passwordValidation(password);
        System.out.println("Enter your cellphone number: ");
        String cellphoneNumber = input.nextLine();
        String phoneNumber = "+27833717970";
        validCellphone(phoneNumber);
        
        System.out.println("\t=============LOGIN=============");
        Login.loginStatus(username, password, firstName, lastName);
    }
    //username verification
    public static void usernameValidation(String username) {
        boolean isValid = username.contains("_") && username.length() <=5;
        if(isValid){
            System.out.println("Username successfully captured");
        }
        else{
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscores and is no more than five characters in length.");
        }
    }
    //password verification
    public static boolean passwordValidation(String password) {
        int passwordLength = password.length();
        boolean hasUpperCase = false;
        boolean hasNumber = false;
        boolean hasSpecialCharacter = false;
        
        for(int i=0; i<password.length(); i++) {
            char ch = password.charAt(i);
            if(Character.isUpperCase(ch)){
             hasUpperCase = true;
            }
            if (Character.isDigit(ch)){
             hasNumber = true;
            }
            if(!Character.isLetterOrDigit(ch)) {
             hasSpecialCharacter  = true; 
            }
           
        }
        
         if(password.length() >=8 && hasUpperCase && hasNumber && hasSpecialCharacter) {
                System.out.println("Password captured successfully");
                return true;
            }
            else{
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character");
                return false;
            }
    }
    //cellphone number verification 
    public static boolean validCellphone(String phoneNumber) {
        String regex = "^\\+[1-9]\\d{1,10}$";
        if(phoneNumber.matches(regex)) {
            System.out.println("Cellphone number successfully added");
            return true;
        }
        else{
            System.out.println("Cellphone number incorrectly formatted or does not contain international code ");
            return false;
        }
    }
}
//end of main class
class Login {
    
    public static boolean loginUser(String loginUsername, String loginPassword, String username, String password, String firstName, String lastName)            
    {
        if(loginUsername.equals(username)&&loginPassword.equals(password)) {
            System.out.print("\nLogin successful! Welcome back " + firstName + " " + lastName + "! It is great to  see you" );
            return true;
        }
        else{
            System.out.println("\nUsername or password incorrect. Please try again.");
            return false;  
        }
        
    }
    
    public static void loginStatus(String username, String password, String firstName, String lastName)
    {
        Scanner input = new Scanner(System.in);
        boolean login = false;
        String loginUsername;
        String loginPassword;
        
        while(!login) {
            
             System.out.println("Enter your username: ");
        loginUsername = input.nextLine();
        
        System.out.println("Enter your password: ");
        loginPassword = input.nextLine();
        
        login = loginUser(loginUsername, loginPassword, username, password, firstName, lastName);
            
        }
        
    }
}
