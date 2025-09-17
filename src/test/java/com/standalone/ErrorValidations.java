package com.standalone;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.TestComponents.BaseTest;
import com.mainFunctionality.CartPage;
import com.mainFunctionality.CheckOutPage;
import com.mainFunctionality.ConfirmationPage;
import com.mainFunctionality.ProductCatalogue;
import com.TestComponents.Retry;

public class ErrorValidations extends BaseTest {

	@Test(groups = { "ErrorHandling" }, retryAnalyzer = Retry.class)
	public void LoginErrorValidation() throws IOException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		landingpage.loginApplication("aglawe.k@gmail.com", "24@firelord");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());

	}

	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingpage.loginApplication("kumaraglawe@outlook.com",
				"Kumar@24@firelord");

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();

		boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");

		AssertJUnit.assertFalse(match);

	}

}
