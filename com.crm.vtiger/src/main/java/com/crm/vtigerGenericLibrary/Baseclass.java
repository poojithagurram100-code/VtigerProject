package com.crm.vtigerGenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.vtiger.ObjectRepository.HomePage;
import com.vtiger.ObjectRepository.LoginPage;

public class Baseclass {
	public static WebDriver driver;
	SeleniumUtility sutil=new SeleniumUtility();
	FileUtils f= new FileUtils();
	@BeforeSuite
	public void connectedDatabase() {
	Reporter.log("connected to database",true);
}
	@BeforeTest
	public void launchBrowser() throws IOException {
	 driver= new ChromeDriver();
	// SeleniumUtility sutil=new SeleniumUtility();
	 sutil.maximizeBrowser(driver);
	 sutil.implicitWait(driver);
	String url=f.readDataFromProperty("url");
	 sutil.navigateToUrl(driver, url);
	Reporter.log("browser launched successfully",true);
	}
	@BeforeMethod
	public void loginToVtiger() throws IOException{
		LoginPage lp=new LoginPage(driver);
		String un=f.readDataFromProperty("username");
		String pw=f.readDataFromProperty("password");
		lp.login(driver,un,pw);
		Reporter.log("logged in sucessfully",true);
	}
	@AfterMethod
	public void logoutFromVtiger() {
		HomePage hp=new HomePage(driver);
		hp.logout(driver);
		
//		HomePage hp=new HomePage(driver);
//		WebElement element=hp.getImgaddress();
//		Actions a=new Actions(driver);
//		a.moveToElement(element).perform();
//		hp.getSignout().click();
		Reporter.log("loggedout successfully",true);
	}
	@AfterTest
	public void closeBrowser() {
		sutil.closeBrowser(driver);
		Reporter.log("browser closed successfully",true);
	}
	@AfterSuite
	public void dissconnectedToDatabase() {
		Reporter.log("database dissconnected",true );
	}
	
}
	
