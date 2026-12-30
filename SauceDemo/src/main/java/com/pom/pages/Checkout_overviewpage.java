package com.pom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout_overviewpage {
	public Checkout_overviewpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
@FindBy(id = "finish")
private WebElement finishbtn;
@FindBy(className = "summary_info")
private WebElement summary;
public WebElement getFinishbtn() {
	return finishbtn;
}
public WebElement getSummary() {
	return summary;
}
}
