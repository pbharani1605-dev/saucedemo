package com.pom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage {
	public Checkoutpage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
@FindBy(id = "first-name")
private WebElement firstname;
@FindBy(id = "last-name")
private WebElement lastname;
@FindBy(id = "postal-code")
private WebElement pincode;
@FindBy(id = "continue")
private WebElement continuebtn;

public WebElement getFirstname() {
	return firstname;
}
public WebElement getLastname() {
	return lastname;
}
public WebElement getPincode() {
	return pincode;
}
public WebElement getContinuebtn() {
	return continuebtn;
}

}
