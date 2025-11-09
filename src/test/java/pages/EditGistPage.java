package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EditGistPage extends BasePage {
    private By editBtn = By.xpath("//a[contains(text(),'Edit')]");
    private By codeField = By.cssSelector("div.CodeMirror textarea");
    private By updateBtn = By.xpath("//button[contains(text(),'Update gist')]");

    public EditGistPage(WebDriver driver) {
        super(driver);
    }

    public void editGist(String newContent) {
        driver.findElement(editBtn).click();
        driver.findElement(codeField).clear();
        driver.findElement(codeField).sendKeys(newContent);
        driver.findElement(updateBtn).click();
    }
}
