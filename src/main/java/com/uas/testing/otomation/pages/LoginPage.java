package com.uas.testing.otomation.pages; // Package diperbaiki

import com.uas.testing.otomation.base.BasePage; // Import diperbaiki
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    @FindBy(id = "login2")
    private WebElement loginMenuButton;

    @FindBy(id = "loginusername")
    private WebElement usernameField;

    @FindBy(id = "loginpassword")
    private WebElement passwordField;

    @FindBy(xpath = "//button[text()='Log in']")
    private WebElement loginButton;

    @FindBy(id = "nameofuser")
    private WebElement nameOfUserLabel;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickLoginMenu() {
        click(loginMenuButton);
    }

    public void enterUsername(String username) {
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public boolean isWelcomeUserDisplayed() {
        try {
            wait.until(d -> nameOfUserLabel.isDisplayed());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}