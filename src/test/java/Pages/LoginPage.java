package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
    WebDriver driver;

    @FindBy(id ="login-heading")
    WebElement LoginHeading_id;
    @FindBy(id = "login-email")
    WebElement LoginUsername_id;
    @FindBy(id = "login-password")
    WebElement LoginPassword_id;
    @FindBy(id = "login-submit")
    WebElement LoginSubmitBtn_id;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public void verifyHeading() {
        LoginHeading_id.isDisplayed();
    }
    public void enterUsername(String email) {
        LoginUsername_id.sendKeys(email);
    }
    public void enterPassword(String password) {
        LoginPassword_id.sendKeys(password);
    }
    public void clickLogin() {
        LoginSubmitBtn_id.click();
    }

}
