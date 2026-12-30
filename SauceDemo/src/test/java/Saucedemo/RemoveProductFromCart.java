package Saucedemo;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.pom.pages.Cartpage;
import com.pom.pages.Loginpage;
import com.pom.pages.productspage;
import com.utilities.PropertyFileUtility;
import com.utilities.WebdriverUtility;

public class RemoveProductFromCart {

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
		Loginpage login=new Loginpage(driver);
		login.getUsername().sendKeys(USERNAME);
		login.getPassword().sendKeys(PASSWORD);
		login.getLoginbtn().click();
		productspage prod=new productspage(driver);
		prod.getAddtocart().click();
		
		String count = prod.getCartnum().getText();
        if(count.equals("1"))
        {
        	System.out.println("pass:product added");
        }
        else
        {
        	System.out.println("fail:product not added");
        }
        WebElement cart = prod.getCarticon();
      
        cart.click();
        Cartpage cpage=new Cartpage(driver);
       WebElement remove = cpage.getRembackpack();
        remove.click();
      
       boolean productremoved= driver.findElements(By.className("cart_item")).isEmpty();
       System.out.println(productremoved);
       if(productremoved) {
    	   System.out.println("product removed from cart");
       }
       else
       {
    	   System.out.println("product not removed from cart");
       }
     
        driver.quit();
       
	}

}
