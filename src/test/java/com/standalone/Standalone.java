package com.standalone;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import com.AbstractComponents.OrderPage;
import com.TestComponents.BaseTest;
import com.mainFunctionality.CartPage;
import com.mainFunctionality.CheckOutPage;
import com.mainFunctionality.ConfirmationPage;
import com.mainFunctionality.ProductCatalogue;

public class Standalone extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		ProductCatalogue productCatalogue = landingpage.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));
		CartPage cartPage = productCatalogue.goToCartPage();

		boolean match = cartPage.verifyProductDisplay(input.get("productName"));

		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckout();
		checkOutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();

		String confrimMessage = confirmationPage.verifyConfirmationMessage();
		Assert.assertTrue(confrimMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void OrderHistoryTest() {
		ProductCatalogue productCatalogue = landingpage.loginApplication("aglawe.k@gmail.com", "Kumar@24@firelord");
		OrderPage orderPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
	}

	

	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "\\src\\test\\java\\com\\data\\PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}

//	public Object[][] getData() {
//		// TODO Auto-generated method stub
//		return new Object[][] { { "aglawe.k@gmail.com", "Kumar@24@firelord", "ZARA COAT 3" },
//				{ "kumaraglawe@outlook.com", "Kumar@24@firelord", "ADIDAS ORIGINAL" } };
//	}

}
