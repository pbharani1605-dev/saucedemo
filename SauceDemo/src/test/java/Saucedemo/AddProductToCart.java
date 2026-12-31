package Saucedemo;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.pom.pages.Loginpage;
import com.pom.pages.productspage;
import com.utilities.PropertyFileUtility;

import com.utilities.WebdriverUtility;

public class AddProductToCart {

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
		//login page
		Loginpage login=new Loginpage(driver);
		login.getUsername().sendKeys(USERNAME);
		login.getPassword().sendKeys(PASSWORD);
		login.getLoginbtn().click();
		//products page
		productspage prod=new productspage(driver);
		prod.getAddtocart().click();
		//driverutility.switchToAlertAndAccept(driver);
		
      prod.getCarticon().click();
       String productname = prod.getAddtocart().getText();
       if(productname.equalsIgnoreCase("Sauce Labs Backpack"))
       {
    	   System.out.println("PASS:product is added to cart");
       }
       else
       {
    	   System.out.println("FAIL:product is not added to cart");
       }
		//the dode is updated
	}

}
