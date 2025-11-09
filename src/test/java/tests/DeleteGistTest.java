package tests;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import pages.LoginPage;

public class DeleteGistTest extends BaseTest {

    @Test
    public void deleteGist() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getProperty("username"), config.getProperty("password"));

        driver.findElement(By.xpath("//summary[contains(text(),'Delete')]")).click();
        driver.findElement(By.xpath("//button[contains(text(),'Delete gist')]")).click();
    }
}
