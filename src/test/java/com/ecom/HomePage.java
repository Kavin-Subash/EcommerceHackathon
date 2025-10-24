package com.ecom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    WebDriver driver;

    @FindBy(xpath = "//a[normalize-space()='Home']")
    public WebElement homeLink;

    @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
    public WebElement signupLoginButton;

    @FindBy(xpath = "//li[10]//a[1]")
    public WebElement loggedInAsText;

    @FindBy(xpath = "//a[normalize-space()='Delete Account']")
    public WebElement deleteAccountButton;

    @FindBy(xpath = "//a[normalize-space()='Cart']")
    public WebElement cartButton;

    @FindBy(xpath = "(//a[contains(text(),'Add to cart')])[1]")
    public WebElement firstProductAddToCart;

    @FindBy(xpath = "//button[normalize-space()='Continue Shopping']")
    public WebElement continueShoppingButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickSignupLogin() {
        signupLoginButton.click();
    }

    public void addFirstProductToCart() {
        firstProductAddToCart.click();
    }

    public void clickContinueShopping() {
        continueShoppingButton.click();
    }

    public void clickCart() {
        cartButton.click();
    }

    public void clickDeleteAccount() {
        deleteAccountButton.click();
    }
}