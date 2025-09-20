package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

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
        HomePageTitle_id.isDisplayed();
    }
    public void clickLearningMaterial() {
        LearningMaterialBtn_id.click();
    }

}
