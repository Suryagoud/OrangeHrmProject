package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
        super(driver);
    }
	
	// Locators
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//button[normalize-space(text()='Login')]");
    private By invalidMessage = By.xpath("//p[text()='Invalid credentials']");
    
    // Actions
    public boolean isUserNameFieldDisplayed(){
    	return isElementDisplayed(usernameField);
    }
    
    public boolean isUserNameFieldEnabled(){
    	return isElementEnabled(usernameField);
    }
    
    public boolean isPasswordFieldDisplayed(){
    	return isElementDisplayed(passwordField);
    }

    public boolean isPasswordFieldEnabled(){
    	return isElementEnabled(passwordField);
    }
    
    public boolean isLoginButtonDisplayed() {
        return isElementDisplayed(loginButton);
    }

    public boolean isLoginButtonEnabled() {
    	return isElementEnabled(loginButton);
    }
    
    public void enterUsername(String username) {
        WebElement usernameElement = driver.findElement(usernameField);
        type(usernameElement, username);
    }
    
    public void enterPassword(String password) {
    	WebElement passwordElement = driver.findElement(passwordField);
    	type(passwordElement, password);
    }
    
    public void clickLogin() {
    	WebElement loginElement = driver.findElement(loginButton);
    	click(loginElement);
    }
    
    public String getErrorMessage() {
    	WebElement errorMsg = driver.findElement(invalidMessage);
    	return getText(errorMsg);	
    }

    public boolean errorMessageDisplayed() {
    	WebElement errorMsg = driver.findElement(invalidMessage);
    	return isElementDisplayed(errorMsg);	
    }
    
    public void login(String username, String password){
    	if(isUserNameFieldDisplayed() && isUserNameFieldEnabled()) {
    		enterUsername(username);
    		if(isPasswordFieldDisplayed() && isPasswordFieldEnabled()) {
    			enterPassword(password);
    		}
    		if(isLoginButtonDisplayed() && isLoginButtonEnabled()) {
    			clickLogin();
    		}
    	}
    	
    }

}
