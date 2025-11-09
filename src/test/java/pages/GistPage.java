package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GistPage extends BasePage {
    private By newGistBtn = By.xpath("//a[contains(@href, '/new') and contains(text(),'New gist')]");

    public GistPage(WebDriver driver) {
        super(driver);
    }

    public void clickNewGist() {
        driver.findElement(newGistBtn).click();
    }
}
