
package base;

import utils.DriverFactory;
import utils.TestFailureExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

@ExtendWith(TestFailureExtension.class)
public class BaseTest {

    protected WebDriver driver;
    protected Properties config;
    protected int explicitWait;



    public WebDriver getDriver() {
    return driver;
}

    @BeforeEach
    public void setUp() throws Exception {

        config = new Properties();

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException(
                    "config.properties not found");
            }

            config.load(new InputStreamReader(
                input, StandardCharsets.UTF_8));
        }

        String browser = System.getProperty(
            "browser", config.getProperty("browser", "chrome"));

        boolean headless = Boolean.parseBoolean(
            System.getProperty(
                "headless",
                config.getProperty("headless", "false")
            )
        );

        explicitWait = Integer.parseInt(
            config.getProperty("explicitWait", "10"));

        driver = DriverFactory.createDriver(browser, headless);

        driver.manage().window().setSize(
            new Dimension(1920, 1080));

        driver.get(config.getProperty("baseUrl"));
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
