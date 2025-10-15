package com.steps;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	WebDriver driver;
	
		@Given("user is on the login page")
		public void user_is_on_the_login_page() {
		  System.out.println("sauce login page");
		  driver = new ChromeDriver();
		  driver.get("https://www.saucedemo.com/");
		}
		@When("entering valid username {string} and password {string}")
		public void entering_valid_username_and_password(String username,String password) {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println(username + "," + password);
			LoginPage pg = new LoginPage(driver);
			pg.login(username, password);
			pg.clickLogin();
			
		}
	 
		@Then("dashboard page should be displayed")
		public void dashboard_page_should_be_displayed() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("dashboard page should be displayed");
			driver.quit();
		}
		@When("enter invalid credentials {string} and {string}")
		public void enter_invalid_credentials_and(String username, String password) {
			System.out.println(username+""+password);
		    
		}
	 
		@Then("dashboard page should not be displayed")
		public void dashboard_page_should_not_be_displayed() {
		    System.out.println("still in login page");
		    driver.quit();
		}
}
