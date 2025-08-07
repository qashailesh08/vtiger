package com.vtiger.tests;

import java.lang.reflect.Method;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.utils.WebUtil;
import com.vtiger.page.HomePage;
import com.vtiger.page.LoginPage;

public class HomePageTests {
	WebUtil obj;

	@BeforeClass
	public void create_report() {
		WebUtil.generateReport("HomePage");
	}

	// TC01_Login_CRM -- Home Page --TC001-- Verify that after log in User Navigate
	// to home page
	@Test(priority = 1)
	public void TC01_Login_CRM(Method meth) {
		String methodName = meth.getName();
		obj = WebUtil.getInstance();
		obj.createReport(methodName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		LoginPage logObj = new LoginPage(obj);
		logObj.userName("admin");
		logObj.userPassword("admin");
		logObj.colorTheme("bluelagoon");
		logObj.loginButton();
		HomePage homeObj = new HomePage(obj);
		homeObj.homePageTitle();
		obj.flushReport();
		obj.quit(2000);
	}

	// TC02_Login_CRM -- Home Pag --TC002-- Verify that all master module are
	// display on home page
	@Test(priority = 2)
	public void TC02_Login_CRM(Method meth) {
		String methodName = meth.getName();
		obj = WebUtil.getInstance();
		obj.createReport(methodName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		LoginPage logObj = new LoginPage(obj);
		logObj.userName("admin");
		logObj.userPassword("admin");
		logObj.colorTheme("woodspice");
		logObj.loginButton();
		HomePage homeObj = new HomePage(obj);
		homeObj.masterModules();
		obj.flushReport();
		obj.quit(2000);
	}

	// TC03_Login_CRM -- Home Page --TC003-- Verify that search box display on home
	// page
	@Test(priority = 3)
	public void TC03_Login_CRM(Method meth) {
		String methodName = meth.getName();
		obj = WebUtil.getInstance();
		obj.createReport(methodName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		LoginPage logObj = new LoginPage(obj);
		logObj.userName("admin");
		logObj.userPassword("admin");
		logObj.colorTheme("alphagrey");
		logObj.loginButton();
		HomePage homeObj = new HomePage(obj);
		homeObj.searchBox();
		obj.flushReport();
		obj.quit(1000);
	}

	@AfterClass
	public void tear_down() {
		obj.flushReport();
		obj.quit(3000);
	}
}
