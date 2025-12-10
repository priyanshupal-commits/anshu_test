package basic_selenium;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;


public class Day_1 {

	public static void main(String[] args) 
	{

		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://www.google.com/");
        String title = driver.getTitle();
        if(title.equals("mGoogle"))
        {
        	System.out.println("This is correct Title");
        }
        else
        {
        	System.out.println("This is not real Title");
        }
        
        
	
        WebElement searchBox = driver.findElement(By.id("APjFqb"));
        searchBox.sendKeys("iphone" + Keys.ENTER);
        

        
     
        
        
	}

}
