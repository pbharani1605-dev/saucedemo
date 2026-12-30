package com.Base_class;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.pom.pages.Loginpage;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;

import com.utilities.WebdriverUtility;

public class BaseClass {
	public PropertyFileUtility property=new PropertyFileUtility();
	public WebDriver driver=null;
	public WebdriverUtility driverutility=new  WebdriverUtility();
	public ExcelFileUtility excel=new ExcelFileUtility();
@BeforeSuite
//database connection
public void configBS() {
	Reporter.log("database connectivity");
}
//opening browser
@Parameters("BROWSER")
@BeforeClass(groups = "regression")
public void configBC(@Optional("") String browser) throws IOException {
	
	String BROWSER=browser;
	if(BROWSER.equals("")) {
		 BROWSER = property.getPropertyFile("browser");
	}
	
	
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
	//maximize window
	driverutility.maximize(driver);
	//implicit wait
	driverutility.implicitlyWait(driver);
}
//login to application
@BeforeMethod(groups = "regression")
public void configBM() throws IOException {
	String URL=property.getPropertyFile("url");
	String USERNAME=property.getPropertyFile("username");
	String PASSWORD = property.getPropertyFile("password");
	Loginpage login=new Loginpage(driver);
	driver.get(URL);
	login.getUsername().sendKeys(USERNAME);
	login.getPassword().sendKeys(PASSWORD);
	login.getLoginbtn().click();
	
}
//logout
@AfterMethod
public void configAM() {
	Reporter.log("logout",true);
}
//closing browser
@AfterClass
public void configAC() {
	driverutility.closeBrowser(driver);
	Reporter.log("browser closed");
}
@AfterSuite
public void configAS()
{
	Reporter.log("after suite executed");
}
}
