package com.vtiger.ObjectRepository;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vtigerGenericLibrary.FileUtils;

public class LoginPage {
	//declaration
	@FindBy(name="user_name")
	private WebElement untbx;
	
	@FindBy(name="user_password")
	private WebElement pwtbx;
	
	@FindBy(id="submitButton")
	private WebElement lgbtn;
	
	//initilization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	    
	//utilization
	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getPwtbx() {
		return pwtbx;
	}

	public WebElement getLgbtn() {
		return lgbtn;
	}
	
	//business logic
	public void login(WebDriver driver,String username,String password) throws IOException {
		LoginPage lp=new LoginPage(driver);
		FileUtils f=new FileUtils();
		
		lp.getUntbx().sendKeys(username);
		
		lp.getPwtbx().sendKeys(password);
		
		lp.getLgbtn().click();
	}
	
	
		
	}

