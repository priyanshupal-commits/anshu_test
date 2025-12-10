package basic_selenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NewTestNG {

    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://formy-project.herokuapp.com/form");
        
    }

    @Test (priority=1)
    public void fillForm() throws InterruptedException {
        driver.findElement(By.id("first-name")).sendKeys("PriYanshu");
        driver.findElement(By.id("last-name")).sendKeys("Anshu");
        driver.findElement(By.id("job-title")).sendKeys("QA");

        String title = driver.getTitle();
        if (title.equals("Formy")) {
            System.out.println("Title is correct");
        } else {
            System.out.println("Title is incorrect. Actual: " + "title");
        }
        
    }
    
    @Test (priority=2)
    public void SelectRadioButton() throws InterruptedException
    
    {
    	driver.get("https://formy-project.herokuapp.com/form");
    	WebElement button = driver.findElement(By.id("radio-button-2"));
    	button.click();
    	System.out.println("Radio Button is Selected");
    	
    }
    
    @Test (priority=3)
    public void checkboxButton() throws InterruptedException
    {
    	driver.get("https://formy-project.herokuapp.com/form");
    	WebElement CheckBox = driver.findElement(By.id("checkbox-1"));
    	CheckBox.click();
    	System.out.println("CheckBox Button is Selected");
    	
    }
    
    @Test (priority=4)
    public void dropdown()
    {
    	WebElement dropdownElement = driver.findElement(By.id("select-menu"));
    	Select dropdown = new Select(dropdownElement);
    	dropdown.selectByIndex(4);
    	System.out.println("Dropdown is Selected");
    }
    
    @Test (priority=5)
    public void date() throws InterruptedException
    {
    	WebElement dateField = driver.findElement(By.id("datepicker"));
    	dateField.click();
    	
    	WebElement day = driver.findElement(By.xpath("/html/body/div[2]/div[1]/table/tbody/tr[5]/td[3]"));
    	day.click();
    	System.out.println("Date is Selected");
    	
    	driver.findElement(By.xpath("/html/body/div[1]/form/div/div[8]/a")).click();
    
    }
    
    @AfterMethod(alwaysRun = true)
    public void captureOnFailure(ITestResult result) 
    {
        if (result.getStatus() == ITestResult.FAILURE) 
        {
            String methodName = result.getMethod().getMethodName();

            // Capture screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String dest = "C:\\Users\\Saransh\\eclipse-workspace\\anshu_test\\Screenshots\\"
                          + methodName + "_" + System.currentTimeMillis() + ".png";

            try 
            {
                FileUtils.copyFile(src, new File(dest));
                System.out.println("Saved screenshot: " + dest);
            } 
            catch (IOException e)
            {
                System.err.println("Failed to save screenshot for: " + methodName);
                e.printStackTrace();
                driver.quit();
            }
        }
    }
    
   
    
}
