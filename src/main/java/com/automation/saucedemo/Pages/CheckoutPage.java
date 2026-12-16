package com.automation.saucedemo.Pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutPage {

    private final Locator firstNameInput;
    private final Locator lastNameInput;
    private final Locator postalCodeInput;
    private final Locator continueButton;
    private final Locator finishButton;
    private final Locator completeHeader;

    public CheckoutPage(Page page) {
        this.firstNameInput = page.getByTestId("firstName");
        this.lastNameInput = page.getByTestId("lastName");
        this.postalCodeInput = page.getByTestId("postalCode");
        this.continueButton = page.getByTestId("continue");
        this.finishButton = page.getByTestId("finish");
        this.completeHeader = page.getByTestId("complete-header");
    }

    public CheckoutPage fillInformation(String firstName, String lastName, String postalCode) {
        firstNameInput.fill(firstName);
        lastNameInput.fill(lastName);
        postalCodeInput.fill(postalCode);
        return this;
    }

    public CheckoutPage continueToOverview() {
        continueButton.click();
        return this;
    }

    public CheckoutPage finish() {
        finishButton.click();
        return this;
    }

    public Locator firstNameInput() { return firstNameInput; }
    public Locator completeHeader() { return completeHeader; }
}
