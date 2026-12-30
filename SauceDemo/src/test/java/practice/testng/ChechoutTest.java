package practice.testng;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.Base_class.BaseClass;
import com.pom.pages.Cartpage;
import com.pom.pages.Checkout_overviewpage;
import com.pom.pages.Checkoutpage;
import com.pom.pages.productspage;
import com.utilities.ExcelFileUtility;

public class ChechoutTest extends BaseClass {
@Test(groups = "regression")
public void checkOut() throws EncryptedDocumentException, IOException {
	
	productspage prod=new productspage(driver);
	//add product
	prod.getAddtocart().click();
	//click on cart icon
		prod.getCarticon().click();
		Cartpage cart=new Cartpage(driver);
		//click on checkout
		cart.getCheckout().click();
		//reading data  from excel
		ExcelFileUtility excel=new ExcelFileUtility();
		String FN = excel.toReadDataFromExcel("Sheet1", 1, 0);
		String LN = excel.toReadDataFromExcel("Sheet1", 1, 1);
		String postal = excel.toReadDataFromExcel("Sheet1", 1, 2);
		Checkoutpage cout=new Checkoutpage(driver);
		//entering data fn,ln and pincode
		cout.getFirstname().sendKeys(FN);
		cout.getLastname().sendKeys(LN);
		cout.getPincode().sendKeys(postal);
		//click on continue button
		cout.getContinuebtn().click();
		Checkout_overviewpage c=new Checkout_overviewpage(driver);
		//verify checkout overview
		Assert.assertTrue(c.getSummary().isDisplayed());
		Reporter.log(" checkout is successful",true);
                
                        
		
}
}
