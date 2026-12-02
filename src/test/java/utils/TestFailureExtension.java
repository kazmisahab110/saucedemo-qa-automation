package utils;

import base.BaseTest;

import org.junit.jupiter.api.extension
    .AfterTestExecutionCallback;

import org.junit.jupiter.api.extension
    .ExtensionContext;

import org.openqa.selenium.WebDriver;

public class TestFailureExtension
        implements AfterTestExecutionCallback {

    @Override
    public void afterTestExecution(
            ExtensionContext context
    ) {

        if (context.getExecutionException().isEmpty()) {
            return;
        }

        Object testInstance =
            context.getRequiredTestInstance();

        if (!(testInstance instanceof BaseTest baseTest)) {
            return;
        }

        WebDriver driver = baseTest.getDriver();

        if (driver == null) {
            return;
        }

        String testName =
            context.getRequiredTestClass().getSimpleName()
            + "_"
            + context.getRequiredTestMethod().getName();

        try {

            ScreenshotUtils.captureScreenshot(
                driver, testName
            );

        } catch (Exception e) {

            System.err.println(
                "Could not capture failure screenshot: "
                + e.getMessage()
            );
        }
    }
}