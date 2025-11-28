package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelDatas;

public class LoginTest extends BaseTest {

	public WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver = initBrowser(prop.getProperty("browser"));
		LoginPage login =new LoginPage(driver);
		login.clickMyaccount();
		login.clickLogin();	
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
	
	@Test(dataProvider ="ilango")
	public void LoginwithValidcredentials(String username, String pword) {			
			Assert.assertEquals(driver.getTitle(), "Account Login");
			//old LoginPage.enterEmail(prop.getProperty("username"));
			LoginPage.enterEmail(username);
			//old LoginPage.enterPassword(prop.getProperty("password"));
			LoginPage.enterPassword(pword);
			LoginPage.clickLogibtn();
			Assert.assertEquals(driver.findElement(By.xpath("//a[contains(text(),'Edit your ')]")).getText(), "Edit your account information");
	}
	
	@DataProvider(name="ilango")
	public Object[][] supplydata() {
		Object[][] data=ExcelDatas.fetchExceldata("Sheet1");
		return data;
	}

}
