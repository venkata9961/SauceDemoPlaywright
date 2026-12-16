package com.automation.saucedemo.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CartPage {

    private final Page page;
    private final Locator cartItems;
    private final Locator itemNames;
    private final Locator checkoutButton;

    public CartPage(Page page) {
        this.page = page;
        this.cartItems = page.locator(".cart_item");
        this.itemNames = page.locator(".cart_item .inventory_item_name");
        this.checkoutButton = page.getByTestId("checkout");
    }

    public CartPage removeItem(String productName) {
        cartItems.filter(new Locator.FilterOptions().setHasText(productName))
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove"))
                .click();
        return this;
    }

    public CheckoutPage checkout() {
        checkoutButton.click();
        return new CheckoutPage(page);
    }

    public Locator cartItems() { return cartItems; }
    public Locator itemNames() { return itemNames; }
}
