package com.prakash.orangehrm;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private WebElement firstVisible(List<By> candidates, String description) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(currentDriver -> {
            for (By locator : candidates) {
                for (WebElement element : currentDriver.findElements(locator)) {
                    if (element.isDisplayed() && element.isEnabled()) {
                        return element;
                    }
                }
            }
            return null;
        });
    }

    private WebElement usernameField() {
        return firstVisible(List.of(
            By.cssSelector("input[autocomplete='username']"),
            By.name("username"),
            By.id("txtUsername"),
            By.cssSelector("input[type='text']")
        ), "username field");
    }

    private WebElement passwordField() {
        return firstVisible(List.of(
            By.cssSelector("input[autocomplete='current-password']"),
            By.name("password"),
            By.id("txtPassword"),
            By.cssSelector("input[type='password']")
        ), "password field");
    }

    private WebElement loginButton() {
        return firstVisible(List.of(
            By.xpath("//button[normalize-space()='Login' or normalize-space()='LOGIN']"),
            By.cssSelector("input[type='submit'][value*='Login' i]"),
            By.cssSelector("button[type='submit']"),
            By.id("btnLogin")
        ), "Login button");
    }

    private void assertStillOnLoginPage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.urlContains("auth/login"));
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("auth/login"),
            "An unauthenticated attempt must remain on the login page");
    }

    @Test
    public void loginFormShouldBeVisible() {
        Assert.assertTrue(usernameField().isDisplayed(), "Username field should be visible");
        Assert.assertTrue(passwordField().isDisplayed(), "Password field should be visible");
        Assert.assertTrue(loginButton().isDisplayed(), "Login button should be visible");
    }

    @Test
    public void emptyLoginShouldNotAuthenticate() {
        loginButton().click();
        assertStillOnLoginPage();
    }

    @Test
    public void invalidDummyCredentialsShouldNotAuthenticate() {
        usernameField().sendKeys("invalid_training_user");
        passwordField().sendKeys("invalid_training_password");
        loginButton().click();
        assertStillOnLoginPage();
    }
}
