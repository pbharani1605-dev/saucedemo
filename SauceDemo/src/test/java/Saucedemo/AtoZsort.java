package Saucedemo;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.utilities.PropertyFileUtility;
import com.utilities.WebdriverUtility;

public class AtoZsort {

	public static void main(String[] args) throws IOException {
		PropertyFileUtility property=new PropertyFileUtility();
		WebdriverUtility driverutility=new  WebdriverUtility();
		String BROWSER=property.getPropertyFile("browser");
		String URL = property.getPropertyFile("url");
	    String USERNAME = property.getPropertyFile("username");
		String PASSWORD = property.getPropertyFile("password");
		
		WebDriver driver=null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		if(BROWSER.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		if(BROWSER.equals("safari"))
		{
			driver=new SafariDriver();
		}
		
		driverutility.maximize(driver);
		driverutility.implicitlyWait(driver);
		driver.get(URL);
		driver.findElement(By.id("user-name")).sendKeys(USERNAME);
		driver.findElement(By.id("password")).sendKeys(PASSWORD);
		driver.findElement(By.id("login-button")).click();
		WebElement sortdropdown = driver.findElement(By.className("product_sort_container"));
		
		driverutility.selectByVisibleText(sortdropdown, "Name (A to Z)");
		System.out.println("sorted from A to Z");

	}

}
