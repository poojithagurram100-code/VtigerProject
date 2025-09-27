package com.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vtigerGenericLibrary.SeleniumUtility;

public class HomePage {
	//declaration
	@FindBy(xpath="//img[@src=\"themes/softed/images/user.PNG\"]")
	private WebElement imgaddress;
	
	@FindBy(linkText="Sign Out")
	private WebElement signout;
	
	@FindBy(linkText="Organizations")
	private WebElement orgelement;
	
	@FindBy(linkText="Contacts")
	private WebElement contactelement;
	
	@FindBy(linkText="Opportunities")
	private WebElement opportuniteselement;


	
	//initilization
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

		
		
	public WebElement getImgaddress() {
		return imgaddress;
	}
	public WebElement getSignout() {
		return signout;
	}
	public WebElement getOrgelement() {
		return orgelement;
	}
	public WebElement getContactelement() {
		return contactelement;
	}
	public WebElement getOpportuniteselement() {
		return opportuniteselement;
	}
	
	
	//bussiness logic
	public void logout(WebDriver driver) {
		HomePage hp=new HomePage(driver);
		WebElement element=hp.getImgaddress();
		SeleniumUtility s=new SeleniumUtility() ;
		s.mouseHover(driver, element);
		hp.getSignout().click();	
	}
//	public void closeBrowser(WebDriver driver) {
//		driver.quit();
//	}
	public void clickOnOrganization(WebDriver driver) {
		HomePage hp=new HomePage(driver);
		hp.getOrgelement().click();
		
	}

}
