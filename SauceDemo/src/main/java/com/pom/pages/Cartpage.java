package com.pom.pages;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	public Cartpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="checkout")
	private WebElement checkout;
	@FindBy(className="inventory_item_name")
	private WebElement itemname;
	@FindBy(id="remove-sauce-labs-backpack")
	private WebElement rembackpack;
	@FindBy(className = "cart_item")
	private List<WebElement> cartitems;
	public WebElement getCheckout() {
		return checkout;
	}
	public WebElement getItemname() {
		return itemname;
	}
	public WebElement getRembackpack() {
		return rembackpack;
	}
	public List<WebElement> getCartitems() {
		return cartitems;
	}
	
	





}
