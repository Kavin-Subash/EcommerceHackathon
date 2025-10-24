package com.ecom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class LoginPage {
    WebDriver driver;

    @FindBy(name = "name")
    public WebElement nameInput;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    public WebElement signupEmailInput;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    public WebElement signupButton;

    @FindBy(id = "id_gender1")
    public WebElement titleMr;

    @FindBy(id = "password")
    public WebElement passwordInput;

    @FindBy(id = "days")
    public WebElement daysSelect;

    @FindBy(id = "months")
    public WebElement monthsSelect;

    @FindBy(id = "years")
    public WebElement yearsSelect;

    @FindBy(id = "first_name")
    public WebElement firstNameInput;

    @FindBy(id = "last_name")
    public WebElement lastNameInput;

    @FindBy(id = "address1")
    public WebElement addressInput;

    @FindBy(id = "country")
    public WebElement countrySelect;

    @FindBy(id = "state")
    public WebElement stateInput;

    @FindBy(id = "city")
    public WebElement cityInput;

    @FindBy(id = "zipcode")
    public WebElement zipcodeİnput;

    @FindBy(id = "mobile_number")
    public WebElement mobileNumberInput;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    public WebElement createAccountButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void fillSignupForm(UserData user) {
        nameInput.sendKeys(user.getUsername());
        signupEmailInput.sendKeys(user.getEmail());
        signupButton.click();
    }

    public void fillAccountInformation(UserData user) {
        titleMr.click();
        passwordInput.sendKeys(user.getPassword());

        new Select(daysSelect).selectByValue(user.getDay());
        new Select(monthsSelect).selectByValue(user.getMonth());
        new Select(yearsSelect).selectByValue(user.getYear());

        firstNameInput.sendKeys(user.getFirstName());
        lastNameInput.sendKeys(user.getLastName());
        addressInput.sendKeys(user.getAddress());

        new Select(countrySelect).selectByVisibleText("India");

        stateInput.sendKeys(user.getState());
        cityInput.sendKeys(user.getCity());
        zipcodeİnput.sendKeys(user.getZipcode());
        mobileNumberInput.sendKeys(user.getMobileNumber());

        createAccountButton.click();
    }
}