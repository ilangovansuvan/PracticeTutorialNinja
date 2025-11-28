package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {
	public WebDriver driver;
	
	
	@BeforeMethod
	public void setUp() {
		driver = initBrowser(prop.getProperty("browser"));
		LoginPage login =new LoginPage(driver);
		login.clickMyaccount();
		LoginPage.clickRegister();	
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}

	@Test
	public void RegisteringAccount() {
		RegisterPage regpage = new RegisterPage(driver);
		regpage.enterFname("ilangovan");
		regpage.enterLname("Suvan");
		regpage.enterEmail("Ilango"+System.currentTimeMillis()+"@gmail.com");
		regpage.enterTele("9443105561");
		regpage.enterPass("12345");
		regpage.confirmPass("12345");
		regpage.clickAgree();
		regpage.clickConfirm();
		Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Your Account Has Been Created!']")).getText(), "Your Account Has Been Created!");
	}
}
