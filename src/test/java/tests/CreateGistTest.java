package tests;

import org.testng.annotations.Test;
import pages.CreateGistPage;
import pages.GistPage;
import pages.LoginPage;

public class CreateGistTest extends BaseTest {

    @Test
    public void createPublicGist() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getProperty("username"), config.getProperty("password"));

        GistPage gistPage = new GistPage(driver);
        gistPage.clickNewGist();

        CreateGistPage createPage = new CreateGistPage(driver);
        createPage.createGist("Test Gist", "example.java", "System.out.println('Hello Gist!');");
    }
}
