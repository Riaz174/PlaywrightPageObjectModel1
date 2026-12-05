package com.qa.opencart.base;

import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.microsoft.playwright.Page;
import com.qa.opencart.factory.PlaywrightFactory;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;

public class BaseTest {
	PlaywrightFactory pf;
	Page page;
	protected Properties prop;
	protected HomePage homePage;
	protected LoginPage loginPage;
	
	@BeforeTest
	public void setup() {
		pf = new PlaywrightFactory();
		prop = pf.init_prop();
		page = pf.initBrowser(prop);
		homePage = new HomePage(page);
		loginPage = new LoginPage(page);
	
	System.out.println("========== BASE TEST SETUP ==========");
	System.out.println("Setup executed successfully");
	System.out.println("prop initialized: " + (prop != null));
	System.out.println("page initialized: " + (page != null));
	System.out.println("homePage initialized: " + (homePage != null));
	System.out.println("loginPage initialized: " + (loginPage != null));
	System.out.println("=====================================");
}
@AfterTest
public void teardown() {
	page.context().browser().close();
	
}

}
