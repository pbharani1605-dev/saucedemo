package practice.testng;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.Base_class.BaseClass;
import com.pom.pages.Cartpage;
import com.pom.pages.productspage;


public class AddProductToCartTest extends BaseClass{
	@Test(groups = "smoke")
public void addProduct()
{
	productspage prod=new productspage(driver);
	//add backpack 
	prod.getAddtocart().click();
	//click on cart icon
	prod.getCarticon().click();
	Cartpage cpage=new Cartpage(driver);
	//cart item name
	 String link = cpage.getItemname().getText();
	 //verifying product is added to cart
	 Assert.assertEquals(link, "Sauce Labs Backpack");
	 Reporter.log("product added successfully",true);
}

}
