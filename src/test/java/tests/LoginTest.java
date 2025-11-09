package tests;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{

	public static void main(String[] args) {
		LoginTest loginTest = new LoginTest();
		
		loginTest.verifyUsernameFieldExist(); loginTest.verifyPasswordFieldExist();
		loginTest.verifyLoginButtonExist(); loginTest.verifyUsernameFieldEnabled();
		loginTest.verifyPasswordFieldEnabled(); loginTest.verifyLoginButtonEnabled();
		 
		loginTest.verifyLoginWithValidCredentials("Admin", "admin123");
		loginTest.verifyLoginWithInvalidCredentials("Admin", "admin12");
	}
	
	public void verifyUsernameFieldExist() {
		try {
			initializeBrowser();
			
			LoginPage loginPage = new LoginPage(driver);
			if (loginPage.isUserNameFieldDisplayed()) {
				logTestResult("Testcase passed");
			}else {
				logTestResult("Testcase Failed");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			tearDown();
		}
	}

	public void verifyPasswordFieldExist() {
		try {
			initializeBrowser();
			
			LoginPage loginPage = new LoginPage(driver);
			if (loginPage.isPasswordFieldDisplayed()) {
				logTestResult("Testcase passed");
			}else {
				logTestResult("Testcase Failed");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			tearDown();
		}
	}

	public void verifyLoginButtonExist() {
		try {
			initializeBrowser();
			
			LoginPage loginPage = new LoginPage(driver);
			if (loginPage.isLoginButtonDisplayed()) {
				logTestResult("Testcase passed");
			}else {
				logTestResult("Testcase Failed");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			tearDown();
		}
	}
	
	public void verifyUsernameFieldEnabled() {
		try {
			initializeBrowser();
			
			LoginPage loginPage = new LoginPage(driver);
			if (loginPage.isUserNameFieldEnabled()) {
				logTestResult("Testcase passed");
			}else {
				logTestResult("Testcase Failed");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			tearDown();
		}
	}
	
	public void verifyPasswordFieldEnabled() {
		try {
			initializeBrowser();
			
			LoginPage loginPage = new LoginPage(driver);
			if (loginPage.isPasswordFieldEnabled()) {
				logTestResult("Testcase passed");
			}else {
				logTestResult("Testcase Failed");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			tearDown();
		}
	}
	
	public void verifyLoginButtonEnabled() {
		try {
			initializeBrowser();
			
			LoginPage loginPage = new LoginPage(driver);
			if (loginPage.isLoginButtonEnabled()) {
				logTestResult("Testcase passed");
			}else {
				logTestResult("Testcase Failed");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			tearDown();
		}
	}
	
	public void verifyLoginWithValidCredentials(String username, String password) {
		try {
			initializeBrowser();
			
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(username, password);
			if (driver.getCurrentUrl().equals("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index")) {
				logTestResult("Testcase passed");
			}else {
				logTestResult("Testcase Failed");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			tearDown();
		}
	}

	public void verifyLoginWithInvalidCredentials(String username, String password) {
		try {
			initializeBrowser();
			
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(username, password);
			if (loginPage.errorMessageDisplayed()) {
				System.out.println(loginPage.getErrorMessage());
				logTestResult("Testcase passed");
			}else {
				logTestResult("Testcase Failed");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			tearDown();
		}
	}
}
