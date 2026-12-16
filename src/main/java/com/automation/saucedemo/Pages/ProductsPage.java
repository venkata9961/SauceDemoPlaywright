package com.automation.saucedemo.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

public class ProductsPage {

    private final Page page;
    private final Locator title;
    private final Locator productItems;
    private final Locator productNames;
    private final Locator productPrices;
    private final Locator cartBadge;
    private final Locator cartLink;
    private final Locator sortDropdown;

    public ProductsPage(Page page) {
        this.page = page;
        this.title = page.getByTestId("title");
        this.productItems = page.getByTestId("inventory-item");
        this.productNames = page.getByTestId("inventory-item-name");
        this.productPrices = page.getByTestId("inventory-item-price");
        this.cartBadge = page.getByTestId("shopping-cart-badge");
        this.cartLink = page.getByTestId("shopping-cart-link");
        this.sortDropdown = page.getByTestId("product-sort-container");
    }

    private Locator productCard(String productName) {
        return productItems.filter(new Locator.FilterOptions().setHasText(productName));
    }

    public ProductsPage addToCart(String productName) {
        productCard(productName)
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add to cart"))
                .click();
        return this;
    }

    public ProductsPage removeFromCart(String productName) {
        productCard(productName)
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove"))
                .click();
        return this;
    }

    // Dropdown by visible text, e.g. "Price (low to high)"
    public ProductsPage sortBy(String visibleLabel) {
        sortDropdown.selectOption(new SelectOption().setLabel(visibleLabel));
        return this;
    }

    public CartPage openCart() {
        cartLink.click();
        return new CartPage(page);
    }

    public Locator title()         { return title; }
    public Locator productItems()  { return productItems; }
    public Locator productNames()  { return productNames; }
    public Locator productPrices() { return productPrices; }
    public Locator cartBadge()     { return cartBadge; }
}