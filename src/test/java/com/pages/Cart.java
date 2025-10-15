package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart {

	WebDriver driver;
	
	@FindBy(id = "add-to-cart-sauce-labs-backpack")
	protected WebElement addToCart;

	
	@FindBy(className = "shopping_cart_link")
	protected WebElement cartButton;
	
	public Cart(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickAddToCart() {
		addToCart.click();
	}
	
	public void clicCartButton() {
		cartButton.click();
	}
}
