package com.cognizant.end_to_end_tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage extends BasePage{
    private final Locator usernameField;
    private final Locator passwordField;
    private final Locator loginButton;
    public Locator errorMessage;
    public Locator loginLogo;

    public LoginPage(Page page){
        super(page);
        this.usernameField = page.locator("#user-name");
        this.passwordField = page.locator("#password");
        this.loginButton = page.locator("#login-button");
    }

    public void navigate(){
        page.navigate("https://www.saucedemo.com/");
    }

    public void enterUsername(String username){
        usernameField.clear();
        usernameField.fill(username);
    }

    public void enterPassword(String password){
        passwordField.clear();
        passwordField.fill(password);
    }

    public ProductHomePage clickLoginButton(){
        loginButton.click();
        return new ProductHomePage(page);
    }

    public Locator getErrorMessage(){
        errorMessage = page.locator("[data-test='error']");
        return errorMessage;
    }

    public Locator getLoginLogo(){
        loginLogo = page.locator(".login_logo");
        return loginLogo;
    }
}
