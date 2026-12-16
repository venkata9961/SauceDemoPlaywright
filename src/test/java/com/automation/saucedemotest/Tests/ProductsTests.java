package com.automation.saucedemotest.Tests;


import com.automation.saucedemotest.Base.BaseTest;
import com.automation.saucedemo.Pages.LoginPage;
import com.automation.saucedemo.Pages.ProductsPage;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertEquals;

public class ProductsTests extends BaseTest {

    private ProductsPage loginAsStandardUser() {
        return new LoginPage(page).open().loginAs("standard_user", "secret_sauce");
    }

    @Test
    public void productListIsCorrect() {                 // 7
        ProductsPage products = loginAsStandardUser();

        assertThat(products.productItems()).hasCount(6);
        assertThat(products.productPrices()).hasCount(6);

        // The list has rendered (hasCount retried), so a snapshot is safe now
        assertEquals(products.productNames().allInnerTexts(), java.util.List.of(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Onesie",
                "Test.allTheThings() T-Shirt (Red)"));
    }

    @Test
    public void sortByPriceLowToHigh() {                 // bonus: dropdown handling
        ProductsPage products = loginAsStandardUser();

        products.sortBy("Price (low to high)");

        assertThat(products.productNames().first()).hasText("Sauce Labs Onesie");
        assertThat(products.productNames().last()).hasText("Sauce Labs Fleece Jacket");
    }
}
