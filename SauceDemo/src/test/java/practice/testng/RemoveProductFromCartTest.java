package practice.testng;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.Base_class.BaseClass;
import com.pom.pages.Cartpage;
import com.pom.pages.productspage;
import com.utilities.WebdriverUtility;

public class RemoveProductFromCartTest extends BaseClass {
@Test(groups = "regression")
public void removeProduct()
{
	productspage prod=new productspage(driver);
	//add product 
	prod.getAddtocart().click();
	Cartpage cart=new Cartpage(driver);
	//verify product is added
	Assert.assertEquals(cart.getItemname().getText(), "Sauce Labs Backpack");
	Reporter.log("added",true);
	//click on remove button
	cart.getRembackpack().click();
	//implimenting explicit wait
	WebdriverUtility driverUtility=new WebdriverUtility();
	driverUtility.explicitWait(driver, cart.getCartitems());
	//verifying product is removed or not
	Assert.assertTrue(cart.getCartitems().isEmpty(), "Product not removed");
	Reporter.log("removed",true);
			
	
		
}

}
