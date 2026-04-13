package com.mycompany.chatapplication;

import java.util.Scanner;

public class ChatApplication {

    public static void main(String[] args) {

        // start of scanner object
        Scanner scanner = new Scanner(System.in);
        // end of scanner object

        System.out.println("*************************************************");
        System.out.println(" Welcome user please enter the following details ");
        System.out.println("*************************************************");


        //  USER INPUT 
        // start of user input

        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter your username: ");
        String username = scanner.nextLine();

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        System.out.print("Enter your phone number: ");
        String phoneNumber = scanner.nextLine();

        // end of user input


        //  CREATE LOGIN OBJECT 
        // start of login object creation
        Login login = new Login(firstName, lastName, username, password, phoneNumber);
        // end of login object creation


        //  VALIDATION OUTPUTS 
        // start of username validation
        if (login.checkUsernameComplexity(username)) {
            System.out.println("Username is correctly formatted");
        } else {
            System.out.println("Username is not correctly formatted");
        }
        // end of username validation


        // start of password validation
        if (login.checkPasswordComplexity(password)) {
            System.out.println("Password is correctly formatted");
        } else {
            System.out.println("Password is not correctly formatted");
        }
        // end of password validation


        // start of phone number validation
        if (login.checkPhoneNumberComplexity(phoneNumber)) {
            System.out.println("Phone number is correctly formatted");
        } else {
            System.out.println("Phone number is not correctly formatted");
        }
        // end of phone number validation


        //  REGISTRATION 
        // start of registration
        String registrationStatus = login.registerUser(username, password, phoneNumber);
        System.out.println("Registration: " + registrationStatus);
        // end of registration


        //  LOGIN PROCESS 
        // start of login process
        if (registrationStatus.equals("Registered successfully")) {

            System.out.println("*****************");
            System.out.println(" LOGIN ");
            System.out.println("*****************");

            System.out.print("Enter username to login: ");
            String loginUsername = scanner.nextLine();

            System.out.print("Enter password to login: ");
            String loginPassword = scanner.nextLine();

            boolean loginSuccessful = login.loginUser(loginUsername, loginPassword);

            System.out.println(login.returnLoginStatus(loginSuccessful));
        }
        // end of login process
    }
}