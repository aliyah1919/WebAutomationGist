package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateGistPage extends BasePage {
    private By descriptionField = By.name("gist[description]");
    private By fileNameField = By.name("gist[contents][][name]");
    private By codeField = By.cssSelector("div.CodeMirror textarea");
    private By createBtn = By.xpath("//button[contains(text(),'Create public gist')]");

    public CreateGistPage(WebDriver driver) {
        super(driver);
    }

    public void createGist(String desc, String filename, String content) {
        driver.findElement(descriptionField).sendKeys(desc);
        driver.findElement(fileNameField).sendKeys(filename);
        driver.findElement(codeField).sendKeys(content);
        driver.findElement(createBtn).click();
    }
}
