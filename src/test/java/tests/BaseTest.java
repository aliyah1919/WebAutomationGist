package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import utils.DriverManager;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected Properties config;

    @BeforeMethod
    public void setUp() throws IOException {
        WebDriver = DriverManager.getDriver();
        config = new Properties();
        config.load(new FileInputStream("src/test/resources/config.properties"));
        driver.get(config.getProperty("base.url"));
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
