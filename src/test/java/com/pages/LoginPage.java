package com.pages;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
 
 
 
public class LoginPage{
 
	private WebDriver driver;
	
	@FindBy(id = "user-name")
	private WebElement usernameInput ;
	
	@FindBy(id = "password")
	private WebElement passwordInput;
	
	@FindBy(id = "login-button")
	private WebElement loginButton;
	
//	constructor
	public LoginPage(WebDriver driver ) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
//	Methods to interact with the page
	public void enterUsername(String username) {
		usernameInput.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		passwordInput.sendKeys(password);
	}
	
	public void clickLogin() {
		loginButton.click();
	}
	
	public void handleAlert() {
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}
	
	public void open() {
		driver.get("https://www.saucedemo.com/");
	}
	
	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		
	}
	
}
