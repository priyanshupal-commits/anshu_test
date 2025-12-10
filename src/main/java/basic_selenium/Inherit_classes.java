package basic_selenium;

import org.openqa.selenium.By;

public class Inherit_classes extends NewTest 
{

	public void Test_inherit()
	{
		driver.findElement(By.className("inventory_item_img")).click();
	}

}
