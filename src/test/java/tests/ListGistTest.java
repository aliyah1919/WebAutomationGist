package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.GistListPage;
import pages.LoginPage;

public class ListGistTest extends BaseTest {

    @Test
    public void seeListOfGists() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getProperty("username"), config.getProperty("password"));

        GistListPage listPage = new GistListPage(driver);
        Assert.assertTrue(listPage.isGistListVisible(), "Gist list should be visible!");
    }
}
