package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginToLearningMaterial {

    WebDriver driver;

    @BeforeTest
    public void launchBowser() {
        driver =new ChromeDriver();
    }
    @Test
    public void openBrowser() throws InterruptedException {
        driver.get("https://www.ndosiautomation.co.za/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
    }
    @Test(priority = 1)
    public void verifyHomePage() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"overview-hero\"]/h2")).isDisplayed();
        Thread.sleep(2000);

    }
    @Test(priority = 2)
    public void clickLearningMaterial() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"nav-btn-practice\"]")).click();
        Thread.sleep(2000);
    }
    @Test(priority = 3)
    public void clickSignUp() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"signup-toggle\"]")).click();
        Thread.sleep(2000);
    }
    @Test(priority = 4)
    public void enterAccountDetails() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"register-firstName\"]")).sendKeys("Tee");
        driver.findElement(By.xpath("//*[@id=\"register-lastName\"]")).sendKeys("Mngoma");
        driver.findElement(By.xpath("//*[@id=\"register-email\"]")).sendKeys("Tee@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"register-password\"]")).sendKeys("TheBoss");
        driver.findElement(By.xpath("//*[@id=\"register-confirmPassword\"]")).sendKeys("TheBoss");
        driver.findElement(By.xpath("//*[@id=\"register-submit\"]")).click();
        Thread.sleep(3000);
    }
    @Test(priority = 5)
    public void enterUsername() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"login-email\"]")).sendKeys("Thandow@gmail.com");
        Thread.sleep(2000);
    }
    @Test(priority = 6)
    public void enterPassword() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"login-password\"]")).sendKeys("Thandow7");
        Thread.sleep(2000);
    }
    @Test(priority = 7)
    public void clickLogin() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"login-submit\"]")).click();
        Thread.sleep(5000);
    }
    @Test(priority = 8)
    public void verifyPracticeAssessment() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"practice-heading\"]")).isDisplayed();
        Thread.sleep(2000);
    }
    @Test(priority = 9)
    public void clickWebAutomation() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"tab-btn-web\"]/span[2]")).click();
        Thread.sleep(2000);
    }
    @Test(priority = 10)
    public void selectDeviceType() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"deviceType\"]")).sendKeys("phone");
        Thread.sleep(2000);
    }
    @Test(priority = 11)
    public void selectBrand() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"brand\"]")).sendKeys("Apple");
        Thread.sleep(2000);
    }
    @Test(priority = 12)
    public void clickStorage() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"storage-256GB\"]")).click();
        Thread.sleep(2000);
    }
    @Test(priority = 13)
    public void selectColor() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"color\"]")).sendKeys("White");
        Thread.sleep(2000);
    }
    @Test(priority = 14)
    public void selectQuantity() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"quantity\"]")).clear();
        driver.findElement(By.xpath("//*[@id=\"quantity\"]")).sendKeys("2");
        Thread.sleep(2000);
    }
    @Test(priority = 15)
    public void enterDeliveryAddress() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"address\"]")).sendKeys("99 JTown");
        Thread.sleep(2000);
    }
    @Test(priority = 16)
    public void clickNext() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"inventory-next-btn\"]")).click();
        Thread.sleep(2000);
    }
    @Test(priority = 17)
    public void confirmDiscount() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"discount-code\"]")).sendKeys("SAVE20");
        Thread.sleep(2000);
    }
    @Test(priority = 18)
    public void applyDiscount() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"apply-discount-btn\"]")).click();
        Thread.sleep(3000);
    }
    @Test(priority = 19)
    public void clickAdd() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"add-to-cart-btn\"]")).click();
        Thread.sleep(2000);
    }
    @Test(priority = 20)
    public void clickLogout() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0, 0);");
        driver.findElement(By.xpath("//*[@id=\"logout-button\"]")).click();
        Thread.sleep(2000);
    }
    @AfterTest
    public void closeBrowser() {
        driver.close();
    }
}