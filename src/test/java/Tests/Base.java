package Tests;

import Pages.HomePage;
import Pages.LoginPage;
import Utils.Browserfactory;
import Utils.TakesScreenshots;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {
    Browserfactory browserFactory = new Browserfactory();
    final WebDriver driver = browserFactory.startBrowser("edge","www.ndosiautomation.co.za/");
    HomePage homePage= PageFactory.initElements(driver,HomePage.class);
    LoginPage loginPage = PageFactory.initElements(driver,LoginPage.class);
    TakesScreenshots takesScreenshots = new TakesScreenshots();
}
