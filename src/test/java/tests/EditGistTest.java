package tests;

import org.testng.annotations.Test;
import pages.EditGistPage;
import pages.LoginPage;

public class EditGistTest extends BaseTest {

    @Test
    public void editExistingGist() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getProperty("username"), config.getProperty("password"));

        EditGistPage editPage = new EditGistPage(driver);
        editPage.editGist("System.out.println('Edited Gist!');");
    }
}
