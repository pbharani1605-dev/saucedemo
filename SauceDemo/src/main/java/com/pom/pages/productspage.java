package com.pom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class productspage {
	public productspage(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="add-to-cart-sauce-labs-backpack")
    private WebElement addtocart;
	@FindBy(xpath = "//a[@data-test='shopping-cart-link']")
	private WebElement carticon;
	@FindBy(xpath = "//span[text()='1']")
private WebElement cartnum;
	@FindBy(className = "product_sort_container")
	private WebElement sort;
	
	public WebElement getAddtocart() {
		return addtocart;
	}
	public WebElement getCarticon() {
		return carticon;
	}
	public WebElement getCartnum() {
		return cartnum;
	}
	public WebElement getSort() {
		return sort;
	}
	
	
	}
