package com.vtiger.tests;

import java.lang.reflect.Method;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.utils.WebUtil;
import com.vtiger.page.LoginPage;

public class LoginTest {

	WebUtil obj;

	@BeforeClass
	public void setReport() {
		WebUtil.generateReport("LoginPage");
		

	}

	// TC01_Login_CRM - TC001
	@Test(priority = 1)
	public void TC01_Login_CRM(Method meth) {
		String mName = meth.getName();
		obj = WebUtil.getInstance();
		obj.createReport(mName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		obj.maxWindow();
		LoginPage pageobj = new LoginPage(obj);
		pageobj.userName("admin");
		pageobj.userPassword("admin");
		pageobj.colorTheme("bluelagoon");
		pageobj.loginButton();
		obj.quit(100);
	}

	// TC02_Login_CRM --TC002
	@Test(priority = 2)
	public void TC02_Login_CRM(Method meth) {
		String mName = meth.getName();
		obj = WebUtil.getInstance();
		obj.createReport(mName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		obj.maxWindow();
		LoginPage pageobj = new LoginPage(obj);
		pageobj.userName("admin");
		pageobj.userPassword("89756");
		pageobj.colorTheme("softed");
		pageobj.loginButton();
		pageobj.loginErrorSMS();
		obj.quit(100);
	}

	// TC03_Login_CRM -TC003
	@Test(priority = 3)
	public void TC03_Login_CRM(Method meth) {
		String mName = meth.getName();
		obj = WebUtil.getInstance();
		obj.createReport(mName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		obj.maxWindow();
		LoginPage pageobj = new LoginPage(obj);
		pageobj.userName("873409");
		pageobj.userPassword("admin");
		pageobj.colorTheme("woodspice");
		pageobj.loginButton();
		obj.quit(100);
	}

//	TC04_Login_CRM -- TC004
	@Test(priority = 4)
	public void TC04_Login_CRM(Method meth) {
		String mName = meth.getName();
		obj = WebUtil.getInstance();
		obj.createReport(mName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		obj.maxWindow();
		LoginPage pageobj = new LoginPage(obj);
		pageobj.userName("");
		pageobj.userPassword("");
		pageobj.colorTheme("alphagrey");
		pageobj.loginButton();
		obj.quit(100);
	}

//   TC05_Login_CRM--TC005
	@Test(priority = 5)
	public void TC05_Login_CRM(Method meth) {
		String mName = meth.getName();
		WebUtil obj = WebUtil.getInstance();
		obj.createReport(mName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		obj.maxWindow();
		LoginPage pageobj = new LoginPage(obj);
		pageobj.current_title("vtiger CRM 5 - Commercial Open Source CRM");
		obj.quit(100);
	}

	// TC06_Login_CRM--TC006
	@Test(priority = 6)
	public void TC06_Login_CRM(Method meth) {
		String mName = meth.getName();
		WebUtil obj = WebUtil.getInstance();
		obj.createReport(mName);
		obj.launchBrowser("chrome");
		obj.openUrl("http://localhost:8888");
		obj.maxWindow();
		LoginPage pageobj = new LoginPage(obj);
		pageobj.userName("admin");
		pageobj.userPassword("admin");
		pageobj.colorTheme("alphagrey");
		pageobj.loginButton();
		pageobj.signOut();
		obj.quit(100);
	}

	@AfterClass
	public void tear_down() {
		obj.author("Shailesh Kumar");
		obj.flushReport();
		obj.quit(100);
	}

}
