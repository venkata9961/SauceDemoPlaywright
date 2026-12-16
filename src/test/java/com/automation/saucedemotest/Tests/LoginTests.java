package com.automation.saucedemotest.Tests;

import com.automation.saucedemotest.Base.BaseTest;
import com.automation.saucedemo.Pages.LoginPage;
import com.automation.saucedemo.Pages.ProductsPage;
import org.testng.annotations.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTests extends BaseTest {

    private static final Pattern LOGIN_URL = Pattern.compile("https://www\\.saucedemo\\.com/?");

    @Test
    public void successfulLogin() {                      // 1
        ProductsPage products = new LoginPage(page).open()
                .loginAs("standard_user", "secret_sauce");

        assertThat(page).hasURL(Pattern.compile(".*inventory\\.html"));
        assertThat(products.title()).hasText("Products");
    }

    @Test
    public void invalidUsernameShowsError() {            // 2
        LoginPage login = new LoginPage(page).open()
                .loginExpectingFailure("wrong_user", "secret_sauce");

        assertThat(login.errorMessage()).containsText("Username and password do not match");
        assertThat(page).hasURL(LOGIN_URL);
    }

    @Test
    public void invalidPasswordShowsError() {            // 3
        LoginPage login = new LoginPage(page).open()
                .loginExpectingFailure("standard_user", "wrong_password");

        assertThat(login.errorMessage()).containsText("Username and password do not match");
    }

    @Test
    public void emptyUsernameShowsError() {              // 4
        LoginPage login = new LoginPage(page).open()
                .loginExpectingFailure("", "secret_sauce");

        assertThat(login.errorMessage()).containsText("Username is required");
    }

    @Test
    public void emptyPasswordShowsError() {              // 5
        LoginPage login = new LoginPage(page).open()
                .loginExpectingFailure("standard_user", "");

        assertThat(login.errorMessage()).containsText("Password is required");
    }

    @Test
    public void lockedOutUserShowsError() {              // 6
        LoginPage login = new LoginPage(page).open()
                .loginExpectingFailure("locked_out_user", "secret_sauce");

        assertThat(login.errorMessage()).containsText("this user has been locked out");
        assertThat(page).hasURL(LOGIN_URL);
    }
}
