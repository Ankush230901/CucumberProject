package com.steps;

import io.cucumber.java.en.Given;

public class BackgroundSteps {

	@Given("User is in login page")
	public void user_is_in_login_page() {
	    System.out.println("Sauce login page");
	}
}
