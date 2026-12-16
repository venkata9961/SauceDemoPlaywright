package com.automation.saucedemotest.Tests;

import com.automation.saucedemotest.Base.BaseTest;
import com.automation.saucedemo.Pages.CartPage;
import com.automation.saucedemo.Pages.LoginPage;
import com.automation.saucedemo.Pages.ProductsPage;
import org.testng.annotations.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartTests extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";

    private ProductsPage loginAsStandardUser() {
        return new LoginPage(page).open().loginAs("standard_user", "secret_sauce");
    }

    @Test
    public void addProductToCart() {                     // 8
        ProductsPage products = loginAsStandardUser();

        products.addToCart(BACKPACK);
        assertThat(products.cartBadge()).hasText("1");

        CartPage cart = products.openCart();
        assertThat(page).hasURL(Pattern.compile(".*cart\\.html"));
        assertThat(cart.cartItems()).hasCount(1);
        assertThat(cart.itemNames()).hasText(BACKPACK);
    }

    @Test
    public void removeProductFromCart() {                // 9
        ProductsPage products = loginAsStandardUser();
        CartPage cart = products.addToCart(BACKPACK).openCart();
        assertThat(cart.cartItems()).hasCount(1);

        cart.removeItem(BACKPACK);

        assertThat(cart.cartItems()).hasCount(0);
    }
}
