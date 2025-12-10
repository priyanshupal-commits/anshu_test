package basic_selenium;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class NewTest {
    WebDriver driver;

    @BeforeMethod
    public void openbrowser() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/v1/");
        Thread.sleep(2000);
    }

    @Test
    public void VerifyTitle() throws InterruptedException {
        String title = driver.getTitle();
        if (title.equals("Swag Labs")) {
            System.out.println("Title matched: " + title);
        } else {
            System.out.println("Title mismatched: " + title);
        }
        Thread.sleep(2000);
    }

    @Test
    public void Login() throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
    }

    @Test
    public void AddToCartItem() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id='inventory_container']/div/div[1]/div[3]/button")).click();
        Thread.sleep(2000);
        String actualText = driver.findElement(By.xpath("//*[@id='item_4_title_link']/div")).getText();
        if (actualText.equals("Sauce Labs Backpack")) {
            System.out.println("Text is matching: " + actualText);
        } else {
            System.out.println("Text is not matching: " + actualText);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void captureOnFailure(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String methodName = result.getMethod().getMethodName();
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String dest = "C:\\Users\\Saransh\\eclipse-workspace\\AppiumDemoo\\Screenshots\\"
                          + methodName + "_" + System.currentTimeMillis() + ".png";
            try {
                FileUtils.copyFile(src, new File(dest));
                System.out.println("Saved screenshot: " + dest);
            } catch (IOException e) {
                System.err.println("Failed to save screenshot for " + methodName);
                e.printStackTrace();
            }
        }
        driver.quit();
    }
}
