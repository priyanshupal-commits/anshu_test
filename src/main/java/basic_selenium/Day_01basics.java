package basic_selenium;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day_01basics
{
	WebDriver  driver;
	public static void main(String[] args)
	{
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://formy-project.herokuapp.com/form");
		String title = driver.getTitle();
		if(title.equals("Formy"))
		{
			System.out.println("This is correct");
			
		}
		else
		{
			System.out.println("This is Incorrect");
		}
		
		driver.findElement(By.id("first-name")).sendKeys("PriYanshu");
		

	}

}
