package com.prakash.orangehrm;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    private final By username = By.id("txtUsername");
    private final By password = By.id("txtPassword");
    private final By loginButton = By.id("btnLogin");

    @Test
    public void loginFormShouldBeVisible() {
        Assert.assertTrue(driver.findElement(username).isDisplayed(), "Username field should be visible");
        Assert.assertTrue(driver.findElement(password).isDisplayed(), "Password field should be visible");
        Assert.assertTrue(driver.findElement(loginButton).isDisplayed(), "Login button should be visible");
    }

    @Test
    public void emptyLoginShouldNotAuthenticate() {
        driver.findElement(loginButton).click();
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfElementLocated(username));
        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"),
            "Empty credentials must not open a protected page");
    }

    @Test
    public void invalidCredentialsShouldNotAuthenticate() {
        driver.findElement(username).sendKeys("invalid_training_user");
        driver.findElement(password).sendKeys("invalid_training_password");
        driver.findElement(loginButton).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.or(
                ExpectedConditions.urlContains("auth/login"),
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".login-form"))
            ));
        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"),
            "Invalid credentials must not open a protected page");
    }
}
