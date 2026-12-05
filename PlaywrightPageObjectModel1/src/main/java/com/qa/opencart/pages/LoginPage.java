package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	private Page page;
	
	//1. String locators
	private String emailId = "//input[@id='input-email']";
	private String password = "//input[@id='input-password']";
	private String loginbutton = "//input[@value='Login']";
	private String forgotPwdLink = "//div[@class='form-group']//a[normalize-space()='Forgotten Password11']";// incorrect locator made to fail
	private String logoutLink = "//a[@class='list-group-item'][normalize-space()='Logout']";
	
	//2.page constructor
	public LoginPage(Page page) {
		this.page = page;
	}
	//3.Page action/methods
	public String getLoginPageTitle() {
		return page.title();
	}
	public boolean isForgotPwdLinkExist() {
	    return page.locator("#content a[href*='route=account/forgotten']")
                .isVisible();
	}
	
	public boolean doLogin(String appUserName, String appPassword) {
		System.out.println("App cred: " + appUserName + ":" + appPassword);
		page.fill(emailId, appUserName);
		page.fill(password, appPassword);
		page.click(loginbutton);
		if(page.isVisible(logoutLink)) {
			System.out.println("user is logged in successfully.....");
			return true;
		}
		return false;
		}
		
		
	}


