package com.qa.opencart.tests;

import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

import org.testng.Assert; 

public class LoginPageTest extends BaseTest {
	
	
	
	@Test(priority = 1)
	public void loginPageNavigationTest() {
		loginPage = homePage.navigateToLoginPage();
		String actLoginPageTitle =loginPage.getLoginPageTitle();
		System.out.println("page acttual Title: " + actLoginPageTitle);
		Assert.assertEquals(actLoginPageTitle, AppConstants.LOGIN_PAGE_TITLE);
	}
	@Test(priority = 2)
	public void forgotPwdLinkExistTest() {
	    loginPage = homePage.navigateToLoginPage();
	   // Assert.assertTrue(loginPage.isForgotPwdLinkExist());
	    Assert.assertTrue(loginPage.isForgotPwdLinkExist());
	
}
	@Test(priority = 3)
	public void appLoginTest() {
		Assert.assertTrue(loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim()));
		
		
	}

}
