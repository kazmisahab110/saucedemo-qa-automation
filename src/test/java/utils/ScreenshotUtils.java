package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class ScreenshotUtils {

    public static Path captureScreenshot(
            WebDriver driver, String testName
    ) throws IOException {

        if (!(driver instanceof TakesScreenshot)) {
            throw new IllegalArgumentException(
                "Driver does not support screenshots"
            );
        }

        String timestamp = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern(
                "yyyy-MM-dd_HH-mm-ss-SSS"
            ));

        String safeTestName = testName.replaceAll(
            "[^a-zA-Z0-9_-]", "_"
        );

        Path directory = Path.of(
            "screenshots", "failures"
        );

        Files.createDirectories(directory);

        Path destination = directory.resolve(
            safeTestName + "_" + timestamp + "_"
            + UUID.randomUUID() + ".png"
        );

        byte[] screenshot = ((TakesScreenshot) driver)
            .getScreenshotAs(OutputType.BYTES);

        Files.write(destination, screenshot);

        System.out.println(
            "Failure screenshot saved: "
            + destination.toAbsolutePath()
        );

        return destination;
    }
}