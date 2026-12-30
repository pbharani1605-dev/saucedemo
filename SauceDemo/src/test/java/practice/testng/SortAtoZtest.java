package practice.testng;



import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.Base_class.BaseClass;
import com.pom.pages.Cartpage;
import com.pom.pages.productspage;
import com.utilities.WebdriverUtility;

public class SortAtoZtest extends BaseClass{
	@Test(groups = "smoke")
	public void sortingAtoZ()
	{
		Cartpage cart=new Cartpage(driver);
		productspage prod=new productspage(driver);
		WebElement sortitem = prod.getSort();
		WebdriverUtility driverUtility=new WebdriverUtility();
		//handling dropdown
		driverUtility.selectByVisibleText(sortitem, "Name (A to Z)");
		List<String> actualList = new ArrayList<>();

        List<WebElement> products =cart.getCartitems();
        for ( WebElement product : products) {
            actualList.add(product.getText());
            List<String> expectedList = new ArrayList<>(actualList);

            Collections.sort(expectedList);
            Assert.assertEquals(actualList, expectedList,
                    "Products are not sorted A to Z!");
          
        }
        Reporter.log("products sorted successfully",true);      
	}

}
