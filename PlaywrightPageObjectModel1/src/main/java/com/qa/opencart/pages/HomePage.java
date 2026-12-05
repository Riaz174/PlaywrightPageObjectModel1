package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
	private Page page;
	
	//1. String locators-OR  These are CSS Selectors
	private String search = "input[name = 'search']";
	private String searchIcon = "div#search button";
	private String searchPageHeader = "div#product-search h1";
	private String loginLink = "//*[text()='Login']"; // CSS Selector; "a:text('login')";
	private String myAccountLink = "//span[normalize-space()='My Account']"; 
	//2. page constructor:
	public HomePage(Page page) {
		this.page = page;
	}
	//3.page actions/methods
	public String getHomePageTitle() {
		String title = page.title();
		System.out.println("Page title is: " + title);
		return title;
	}
	public String getHomePageURL() {
		String url = page.url();
		System.out.println("Page url is: " + url);
		return url;
	}
	public String doSearch(String productName) {
		page.fill(search, productName);
		page.click(searchIcon);
		String header = page.textContent(searchPageHeader);
		System.out.println("search header is: " + header);
		return header;
		
	}
	public LoginPage navigateToLoginPage() {
		page.click(myAccountLink);
		page.click(loginLink);
		return new LoginPage(page);
	}

}
