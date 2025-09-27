package com.crm.vtiger.organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.vtigerGenericLibrary.Baseclass;
import com.crm.vtigerGenericLibrary.FileUtils;
import com.crm.vtigerGenericLibrary.JavaUtility;
import com.crm.vtigerGenericLibrary.ListenerImplementation;
import com.vtiger.ObjectRepository.HomePage;
import com.vtiger.ObjectRepository.Organizationpage;

@Listeners(ListenerImplementation.class)
public class Organizations extends Baseclass {
	
	@Test
	public void createOrg() throws EncryptedDocumentException, IOException {
		
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganization(driver);
		Organizationpage op=new Organizationpage(driver);
		FileUtils f= new FileUtils();
		JavaUtility jutil=new JavaUtility();
		int ran=jutil.getRandom(10);
		String name=f.readDataFromExcel("Orgdata", 1, 1);
		op.createorg(driver,name+" "+ran,"Engineering");
		
	}
	@Test
	public void intentionallyFail() {
		Assert.fail();
	}
	

}
