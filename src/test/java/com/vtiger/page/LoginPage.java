package com.vtiger.page;

import java.util.logging.LogRecord;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utils.LogReport;
import com.utils.WebUtil;

public class LoginPage {

	private WebUtil util;

	public LoginPage(WebUtil util) {
		this.util = util;
		PageFactory.initElements(util.getDriver(), this);
	}

	@FindBy(name = "user_name")
	private WebElement userNameTB;

	@FindBy(name = "user_password")
	private WebElement passwordTB;

	@FindBy(name = "login_theme")
	private WebElement colorTheme;

	@FindBy(name = "Login")
	private WebElement loginBT;

	@FindBy(xpath = "//font[contains(text(),'You must specify a valid username and password.')]")
	private WebElement errorMessage;

	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement signOutBT;

	public void userName(String userName) {
		util.clear(userNameTB, "UserName");
		util.inputValue(userNameTB, userName, "UserName");
	}

	public void userPassword(String password) {
		util.clear(passwordTB, "User Password");
		util.inputValue(passwordTB, password, "User Password");
	}

	public void colorTheme(String colorTheme) {
		util.selectByValue(this.colorTheme, colorTheme, "Color Theme");
	}

	public void loginButton() {
		util.click(loginBT, "Login Button");
	}

	public void loginErrorSMS() {
		util.stringValidation(errorMessage.getText(), "You must specify a valid username and password.",
				"Invalid Login");
	}

	public void current_title(String expectedTitle) {
		String actualTitle = util.getDriver().getTitle();
		util.stringValidation(actualTitle, expectedTitle, "Login Page Title");
	}

	public void signOut() {
		util.click(signOutBT, "Sign Out Button");
	}

}
