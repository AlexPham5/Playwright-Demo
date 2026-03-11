package com.cognizant.end_to_end_tests.steps;

import com.cognizant.end_to_end_tests.pages.LoginPage;
import com.cognizant.end_to_end_tests.pages.ProductHomePage;
import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AuthSteps {
    private static Playwright playwright;
    private static Browser browser;
    private BrowserContext context;
    private Page page;
    private LoginPage loginPage;
    private ProductHomePage productHomePage;

    @Before
    public void globalSetUp(){
        System.out.println("Setting up playwright, browser, context, and page");
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(true)
        );
        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1920, 1080)
        );
        page = context.newPage();
        loginPage = new LoginPage(page);
    }

    @After
    public void globalTearDown(){
        browser.close();
        playwright.close();
        context.close();
    }

    @Given("the user is on the login screen")
    public void userOnLoginScreen(){
        loginPage.navigate();
        assertThat(loginPage.getPage()).hasURL("https://www.saucedemo.com/");
    }

    @When("the user enters username {string}")
    public void the_user_enters_username(String username) {
        loginPage.enterUsername(username);
    }
    @When("the user enters password {string}")
    public void the_user_enters_password(String password) {
        loginPage.enterPassword(password);
    }
    @When("the user clicks the login button")
    public void the_user_clicks_the_login_button() {
        productHomePage = loginPage.clickLoginButton();
    }
    @Then("the user is redirected to the product homepage")
    public void the_user_is_redirected_to_the_product_homepage() {
        assertThat(productHomePage.getPage()).hasURL("https://www.saucedemo.com/inventory.html");
    }
    @Then("a message indicates the credentials are invalid")
    public void a_message_indicates_the_credentials_are_invalid() {
        assertThat(loginPage.getErrorMessage()).hasText("Epic sadface: Username and password do not match any user in this service");
    }
    @Then("the user remains on the login page")
    public void the_user_remains_on_the_login_page() {
        assertThat(loginPage.getLoginLogo()).hasText("Swag Labs");
    }
}
