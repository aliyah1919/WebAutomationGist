package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GistListPage extends BasePage {
    private By gistList = By.cssSelector("div.gist-snippet");

    public GistListPage(WebDriver driver) {
        super(driver);
    }

    public boolean isGistListVisible() {
        return driver.findElements(gistList).size() > 0;
    }
}
