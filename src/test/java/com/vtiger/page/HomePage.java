package com.vtiger.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utils.WebUtil;

public class HomePage {

	WebUtil util;

	public HomePage(WebUtil util) {
		this.util = util;
		PageFactory.initElements(util.getDriver(), this);
	}

	// My Home Page
	@FindBy(xpath = "//a[text()='My Home Page']")
	private WebElement myHomePageLT;

	// Marketing
	@FindBy(xpath = "//a[text()='Marketing']")
	private WebElement marketingLT;

	// Sales
	@FindBy(xpath = "//a[text()='Sales']")
	private WebElement salesLT;

	// Support
	@FindBy(xpath = "//a[text()='Support']")
	private WebElement supportLT;

	// Analitycs
	@FindBy(xpath = "//a[text()='Analytics']")
	private WebElement analitycsLT;

	// Inventory
	@FindBy(xpath = "//a[text()='Inventory']")
	private WebElement inventoryLT;

	// Tools
	@FindBy(xpath = "//a[text()='Tools']")
	private WebElement toolsLT;

	// Settings
	@FindBy(xpath = "(//a[text()='Settings'])[1]")
	private WebElement settingsLT;

	// Sign Out
	@FindBy(linkText = "Sign Out")
	private WebElement signOutBT;

	// Search Box
	@FindBy(xpath = "//input[@name='query_string']")
	private WebElement searchTB;

	// Find Button
	@FindBy(xpath = "//input[@value='Find']")
	private WebElement findBT;

	public void masterModules() {
		util.verifyDisplayed(myHomePageLT, true, "My Home Page");
		util.verifyDisplayed(marketingLT, true, "Marketing");
		util.verifyDisplayed(salesLT, true, "Sales");
		util.verifyDisplayed(supportLT, true, "Support");
		util.verifyDisplayed(analitycsLT, true, "Analytics");
		util.verifyDisplayed(inventoryLT, true, "Inventory");
		util.verifyDisplayed(settingsLT, true, "Settings");
	}

	public void searchBox() {
		util.verifyDisplayed(searchTB, true, "Search Box");
		util.verifyDisplayed(findBT, true, "Find Button");
	}

	public void homePageTitle() {
		util.verifyTitle("admin - My Home Page - Home - vtiger CRM 5 - Commercial Open Source CRM", "Home Page Title");
	}

}
