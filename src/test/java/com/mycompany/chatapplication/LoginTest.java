
package com.mycompany.chatapplication;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    // a method that helps to create a Login object
    private Login createLogin() {
        return new Login(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976"
        );
    }

  

    @Test
    public void testUsernameCorrectFormat() {
        Login instance = createLogin();

        boolean result = instance.checkUsernameComplexity("kyl_1");
        assertTrue(result);
    }

    @Test
    public void testUsernameIncorrectFormat() {
        Login instance = createLogin();

        boolean result = instance.checkUsernameComplexity("kyle!!!!!!!");
        assertFalse(result);
    }


    @Test
    public void testPasswordMeetsRequirements() {
        Login instance = createLogin();

        boolean result = instance.checkPasswordComplexity("Ch&&sec@ke99!");
        assertTrue(result);
    }

    @Test
    public void testPasswordDoesNotMeetRequirements() {
        Login instance = createLogin();

        boolean result = instance.checkPasswordComplexity("password");
        assertFalse(result);
    }


    @Test
    public void testPhoneNumberCorrectFormat() {
        Login instance = createLogin();

        boolean result = instance.checkPhoneNumberComplexity("+27838968976");
        assertTrue(result);
    }

    @Test
    public void testPhoneNumberIncorrectFormat() {
        Login instance = createLogin();

        boolean result = instance.checkPhoneNumberComplexity("08966553");
        assertFalse(result);
    }

   

    @Test
    public void testLoginSuccessful() {
        Login instance = createLogin();

        boolean result = instance.loginUser("kyl_1", "Ch&&sec@ke99!");
        assertTrue(result);
    }

    @Test
    public void testLoginFailed() {
        Login instance = createLogin();

        boolean result = instance.loginUser("wrongUser", "wrongPass");
        assertFalse(result);
    }

    

    @Test
    public void testRegisterUserSuccess() {
        Login instance = createLogin();

        String result = instance.registerUser(
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976"
        );

        assertEquals("Registered successfully", result);
    }


    @Test
    public void testReturnLoginStatusSuccess() {
        Login instance = createLogin();

        String result = instance.returnLoginStatus(true);
        assertEquals(
                "Welcome Kyle Smith it is great to see you again",
                result
        );
    }

    @Test
    public void testReturnLoginStatusFail() {
        Login instance = createLogin();

        String result = instance.returnLoginStatus(false);
        assertEquals(
                "Username or password incorrect please try again",
                result
        );
    }
}