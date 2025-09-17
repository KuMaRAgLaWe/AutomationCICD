package com.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.TestComponents.BaseTest;
import com.mainFunctionality.CartPage;
import com.mainFunctionality.CheckOutPage;
import com.mainFunctionality.ConfirmationPage;
import com.mainFunctionality.LandingPage;
import com.mainFunctionality.ProductCatalogue;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionimpl extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;

	@Given("I landed on Ecommerce Page")

	public void I_landed_on_Ecommerce_Page() throws IOException {

		landingpage = launchApplication();

	}

	@Given("^Logged in with username (.+) and password (.+)$")

	public void logged_in_username_and_password(String username, String password) {
		productCatalogue = landingpage.loginApplication(username, password);
	}

	@When("^I add product (.+) to cart$")

	public void i_add_product_to_cart(String productName) throws InterruptedException {
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}

	@And("^Checkout (.+) and submit the order$")
	public void checkout_submit_the_order(String productName) {
		CartPage cartPage = productCatalogue.goToCartPage();

		boolean match = cartPage.verifyProductDisplay(productName);

		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckout();
		checkOutPage.selectCountry("india");
		confirmationPage = checkOutPage.submitOrder();
	}

	
	@Then("^\"([^\"]*)\" message is displayed on ConformationPage$")
	public void message_displayed_conformationPage(String expectedMessage) {
	    String confirmMessage = confirmationPage.verifyConfirmationMessage();
	    Assert.assertTrue(confirmMessage.equalsIgnoreCase(expectedMessage));
	    driver.close();
	}
	
	@Then("^\"([^\"]*)\" message is displayed$")
	public void message_displayed(String expMessage) {
		Assert.assertEquals(expMessage, landingpage.getErrorMessage());
		driver.close();
	}


}
