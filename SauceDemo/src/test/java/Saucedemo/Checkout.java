package Saucedemo;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.pom.pages.Loginpage;
import com.pom.pages.productspage;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;
import com.utilities.WebdriverUtility;

public class Checkout {

	public static void main(String[] args) throws IOException {
		PropertyFileUtility property=new PropertyFileUtility();
		WebdriverUtility driverutility=new  WebdriverUtility();
		ExcelFileUtility excelutility=new ExcelFileUtility();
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
		Loginpage login=new Loginpage(driver);
		login.getUsername().sendKeys(USERNAME);
		login.getPassword().sendKeys(PASSWORD);
		login.getLoginbtn().click();
		productspage prod=new productspage(driver);
	prod.getAddtocart().click();
		prod.getCarticon().click();
		driver.findElement(By.id("checkout")).click();
		String FIRSTNAME = excelutility.toReadDataFromExcel("Sheet1", 1, 0);
		String LASTNAME = excelutility.toReadDataFromExcel("Sheet1", 1, 1);
		String POSTAL = excelutility.readNumericdataFromExcel("Sheet1", 1, 2);
		String POSTALCODE=String.valueOf(POSTAL);
		driver.findElement(By.id("first-name")).sendKeys(FIRSTNAME);
		driver.findElement(By.id("last-name")).sendKeys(LASTNAME);
		driver.findElement(By.id("postal-code")).sendKeys(POSTALCODE);
		driver.findElement(By.id("continue")).click();
		String text = driver.findElement(By.className("title")).getText();
		if(text.equalsIgnoreCase("Checkout: Overview"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
        driver.quit();

	}

}
