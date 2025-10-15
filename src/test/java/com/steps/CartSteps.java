package com.steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.pages.Cart;
import com.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartSteps {

	WebDriver driver ;
	LoginPage loginPage;
	Cart cart;
	@Given("User is in dashboard page")
	public void user_is_in_dashboard_page() {
	    driver = new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	    loginPage = new LoginPage(driver);
	    loginPage.login("standard_user", "secret_sauce");
	    loginPage.clickLogin();
	}

	@When("clicking on {string} button")
	public void clicking_on_button() {
	    cart = new Cart(driver);
	    cart.clickAddToCart();
	    cart.clicCartButton();
	    
	}

	@Then("product should be added to cart")
	public void product_should_be_added_to_cart() {
		System.out.println("prduct added to cart");
//		driver.quit();
	}
}
