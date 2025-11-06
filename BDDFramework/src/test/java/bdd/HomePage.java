package bdd;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    WebDriver driver;

    @FindBy(xpath = "//h1[contains(text(),'Logged In Successfully')]")
    WebElement lblSuccess;

    @FindBy(xpath = "//a[text()='Log out']")
    WebElement btnLogout;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isLoginMessageDisplayed() { return lblSuccess.isDisplayed(); }
    public void clickLogout() { btnLogout.click(); }
}
