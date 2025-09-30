package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class HomePage {
    WebDriver driver;

    @FindBy(id = "overview-section")
    WebElement HomePageTitle_id;
    @FindBy(id = "nav-btn-practice")
    WebElement LearningMaterialBtn_id;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    public void verifyHomePage() {
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(visibilityOf(HomePageTitle_id));
        HomePageTitle_id.isDisplayed();
    }
    public void clickLearningMaterial() {
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(visibilityOf(LearningMaterialBtn_id));
        LearningMaterialBtn_id.click();
    }

}
