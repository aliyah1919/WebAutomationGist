package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By signInBtn = By.xpath("//a[contains(text(),'Sign in')]");
    private By usernameInput = By.id("login_field");
    private By passwordInput = By.id("password");
    private By submitBtn = By.name("commit");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        driver.findElement(signInBtn).click();
        driver.findElement(usernameInput).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(submitBtn).click();
    }
}
