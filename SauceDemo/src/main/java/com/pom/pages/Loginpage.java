package com.pom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	public Loginpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
@FindBy(id = "user-name")
private WebElement username;
@FindBy(id = "password")
private WebElement password;
@FindBy(id="login-button")
private WebElement loginbtn;
public WebElement getUsername() {
	return username;
}
public WebElement getPassword() {
	return password;
}
public WebElement getLoginbtn() {
	return loginbtn;
}

}
