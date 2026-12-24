package com.prakash.orangehrm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Saves a screenshot when a UI test fails; never captures credentials in logs. */
public class FailureScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (!(instance instanceof BaseTest)) {
            return;
        }

        WebDriver driver = ((BaseTest) instance).driver;
        if (!(driver instanceof TakesScreenshot)) {
            return;
        }

        try {
            Path screenshotDirectory = Path.of("target", "screenshots");
            Files.createDirectories(screenshotDirectory);

            String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
            String safeTestName = result.getMethod().getMethodName()
                .replaceAll("[^a-zA-Z0-9_-]", "_");
            Path destination = screenshotDirectory.resolve(
                safeTestName + "_" + timestamp + ".png"
            );

            byte[] screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BYTES);
            Files.write(destination, screenshot);
            System.out.println("Failure screenshot saved: " + destination);
        } catch (IOException | RuntimeException exception) {
            System.err.println("Could not save failure screenshot: "
                + exception.getClass().getSimpleName());
        }
    }
}
