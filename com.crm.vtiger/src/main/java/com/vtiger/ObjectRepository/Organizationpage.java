package com.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vtigerGenericLibrary.SeleniumUtility;

public class Organizationpage {
	//declaration
	@FindBy(xpath="//img[@alt='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name="accountname")
	private WebElement orgname;
	
	@FindBy(name="industry")
	private WebElement industry;
	
	@FindBy(name="accounttype")
	private WebElement typeaddress;
	
	@FindBy(name="assigntype")
	private WebElement typeassign;
	
	@FindBy(name="button")
	private WebElement savebt;
	
	
	public WebElement getIndustry() {
		return industry;
	}
	public WebElement getTypeaddress() {
		return typeaddress;
	}
	public WebElement getTypeassign() {
		return typeassign;
	}
	public WebElement getSavebt() {
		return savebt;
	}
	//initialization
	public Organizationpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getPlusicon() {
		return plusicon;
	}
	public WebElement getOrgname() {
		return orgname;
	}
	public void createorg(WebDriver driver, String name, String value) {
		Organizationpage op=new Organizationpage(driver);
		op.getOrgname().sendKeys(name);
		WebElement address1=op.getIndustry();
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.selectOptionByValue(address1,value);
	}

}
