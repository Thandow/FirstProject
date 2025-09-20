package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
    WebDriver driver;

    @FindBy(id = "login-email")
    WebElement LoginUsername_id;
    @FindBy(id = "login-password")
    WebElement LoginPassword_id;
    @FindBy(id = "login-submit")
    WebElement LoginSubmitBtn_id;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public void enterUsername() {
        LoginUsername_id.sendKeys("Thandow@gmail.com");
    }
    public void enterPassword() {
        LoginPassword_id.sendKeys("Thandow7");
    }
    public void clickLogin() {
        LoginSubmitBtn_id.click();
    }

}
