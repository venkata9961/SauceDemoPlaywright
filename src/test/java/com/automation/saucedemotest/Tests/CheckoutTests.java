package com.automation.saucedemotest.Tests;

import com.automation.saucedemotest.Base.BaseTest;
import com.automation.saucedemo.Pages.CheckoutPage;
import com.automation.saucedemo.Pages.LoginPage;
import org.testng.annotations.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutTests extends BaseTest {

    @Test
    public void completeCheckout() {                     // 10
        CheckoutPage checkout = new LoginPage(page).open()
                .loginAs("standard_user", "secret_sauce")
                .addToCart("Sauce Labs Backpack")
                .openCart()
                .checkout();

        assertThat(page).hasURL(Pattern.compile(".*checkout-step-one\\.html"));

        checkout.fillInformation("Sai", "Kumar", "500001")
                .continueToOverview();
        assertThat(page).hasURL(Pattern.compile(".*checkout-step-two\\.html"));

        checkout.finish();

        assertThat(page).hasURL(Pattern.compile(".*checkout-complete\\.html"));
        assertThat(checkout.completeHeader()).hasText("Thank you for your order!");
    }
}
