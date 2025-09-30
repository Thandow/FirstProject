package Tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class NdosiTest extends Base {

    @Test
    public void verifyHomePageIsDisplayedTests() {
        homePage.verifyHomePage();
        takesScreenshots.takesSnapShot(driver, "Home Page");
    }
    @Test(dependsOnMethods = "verifyHomePageIsDisplayedTests")
    public void clickLearningMaterialTest() {
        homePage.clickLearningMaterial();
    }
    @Test(dependsOnMethods = "clickLearningMaterialTest")
    public void verifyLoginHeadingTest(){
        loginPage.verifyHeading();
    }
    @Test(dependsOnMethods = "verifyLoginHeadingTest")
    public void typeUsername() {
        loginPage.enterUsername("Thandow@gmail.com");
    }
    @Test(dependsOnMethods = "typeUsername")
    public void  typePassword() {
        loginPage.enterPassword("Thandow7");
    }
    @Test(dependsOnMethods = "typePassword")
    public void clickLoginBtnTest() {
        loginPage.clickLogin();
    }
    @AfterTest
    public void closeBrowser() {
        driver.close();
    }
}
