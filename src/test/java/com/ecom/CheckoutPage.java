package com.ecom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
    WebDriver driver;




    @FindBy(xpath = "//ul[@id='address_delivery']/li[2]")
    public WebElement deliveryName;

    @FindBy(xpath = "//ul[@id='address_delivery']/li[4]")
    public WebElement deliveryAddress;

    @FindBy(xpath = "//ul[@id='address_delivery']/li[6]")
    public WebElement deliveryCityStateZip;

    @FindBy(xpath = "//ul[@id='address_delivery']/li[8]")
    public WebElement deliveryPhone;


    @FindBy(xpath = "//ul[@id='address_invoice']/li[2]")
    public WebElement billingName;

    @FindBy(xpath = "//ul[@id='address_invoice']/li[4]")
    public WebElement billingAddress;

    @FindBy(xpath = "//ul[@id='address_invoice']/li[6]")
    public WebElement billingCityStateZip;

    @FindBy(xpath = "//ul[@id='address_invoice']/li[8]")
    public WebElement billingPhone;



    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getDeliveryAddressText() {
        return deliveryName.getText() + " " + deliveryAddress.getText() + " " + deliveryCityStateZip.getText() + " " + deliveryPhone.getText();
    }

    public String getBillingAddressText() {
        return billingName.getText() + " " + billingAddress.getText() + " " + billingCityStateZip.getText() + " " + billingPhone.getText();
    }
}