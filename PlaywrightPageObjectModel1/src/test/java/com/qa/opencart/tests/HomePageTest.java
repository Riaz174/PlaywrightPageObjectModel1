package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;



public class HomePageTest extends BaseTest {
	
	@Test
	public void homePageTitleTest() {
		String actualTitle = homePage.getHomePageTitle();
		Assert.assertEquals(actualTitle, "Checking your browser before accessing. Just a moment...");
	}
	@Test
	public void homePageURL() {
		String actualTitle = homePage.getHomePageURL();
		Assert.assertEquals(actualTitle, "https://naveenautomationlabs.com/opencart/");
	}
	@DataProvider
	public Object[][]getProductData(){
		return new Object[][] {
			{"Macbook"},
			{"iMac"},
			{"Samsung"}
		};
		
	}
	@Test(dataProvider= "getProductData")
	public void searchTest(String productName) {
		String actSearchHeader = homePage.doSearch(productName);
		Assert.assertEquals(actSearchHeader, "Search - " + productName);
	}
		
	
		
		
	}


