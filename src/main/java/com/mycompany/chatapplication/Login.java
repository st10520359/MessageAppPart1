package com.mycompany.chatapplication;

public class Login {

    // GLOBAL VARIABLES
    // start of global variables
    private String givenName;
    private String familyName;
    private String storedUsername;
    private String storedPassword;
    private String storedPhone;
    // end of global variables


    // CONSTRUCTOR
    // start of constructor
    public Login(String givenName, String familyName, String storedUsername, String storedPassword, String storedPhone) {
        this.givenName = givenName;
        this.familyName = familyName;
        this.storedUsername = storedUsername;
        this.storedPassword = storedPassword;
        this.storedPhone = storedPhone;
    }
    // end of constructor


    //USERNAME VALIDATION
    // start of checkUsernameComplexity
    public boolean checkUsernameComplexity(String usernameInput) {

        // checking if username contains underscore
        if (!usernameInput.contains("_")) {
            return false;
        }

        // checking if username length is 5 characters or less
        return usernameInput.length() <= 5;
    }
    // end of checkUsernameComplexity


    //PASSWORD VALIDATION 
    // start of checkPasswordComplexity
    public boolean checkPasswordComplexity(String passwordInput) {

        // checking for uppercase letter
        boolean hasUpperCase = passwordInput.matches(".*[A-Z].*");

        // checking for number
        boolean hasDigit = passwordInput.matches(".*\\d.*");

        // checking for special character
        boolean hasSpecialChar = passwordInput.matches(".*[^a-zA-Z0-9].*");

        // checking minimum length
        boolean validLength = passwordInput.length() >= 8;

        return hasUpperCase && hasDigit && hasSpecialChar && validLength;
    }
    // end of checkPasswordComplexity


    //  PHONE NUMBER VALIDATION 
    // start of checkPhoneNumberComplexity
    public boolean checkPhoneNumberComplexity(String phoneInput) {

        // checking if phone number starts with +27 and is correct length
        return phoneInput.startsWith("+27") && phoneInput.length() == 12;
    }
    // end of checkPhoneNumberComplexity


    // LOGIN VALIDATION 
    // start of loginUser
    public boolean loginUser(String enteredUsername, String enteredPassword) {

        // checking username and password against stored values
        return enteredUsername.equals(storedUsername)
                && enteredPassword.equals(storedPassword);
    }
    // end of loginUser


    //  REGISTRATION VALIDATION 
    // start of registerUser
    public String registerUser(String usernameInput, String passwordInput, String phoneInput) {

        // validating username
        if (!checkUsernameComplexity(usernameInput)) {
            return "Username is not correctly formatted";
        }

        // validating password
        if (!checkPasswordComplexity(passwordInput)) {
            return "Password is not correctly formatted";
        }

        // validating phone number
        if (!checkPhoneNumberComplexity(phoneInput)) {
            return "Phone number is not correctly formatted";
        }

        return "Registered successfully";
    }
    // end of registerUser


    //  LOGIN STATUS MESSAGE 
    // start of returnLoginStatus
    public String returnLoginStatus(boolean isLoginSuccessful) {

        if (isLoginSuccessful) {
            return "Welcome " + givenName + " " + familyName + " it is great to see you again";
        }

        return "Username or password incorrect please try again";
    }
    // end of returnLoginStatus

}