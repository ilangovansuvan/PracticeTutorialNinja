package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='My Account']")
	private WebElement Myaccount;
	
	@FindBy(linkText = "Login")
	private WebElement Login;
	
	
	@FindBy(id="input-email")
	private static WebElement email;
	
	@FindBy(id="input-password")
	private static WebElement password;
	
	@FindBy(xpath = "//input[@value='Login']")
	private static WebElement loginBtn;
	
	@FindBy(linkText = "Register")
	private static WebElement registerbtn;
	
	//actions methods
	public void clickMyaccount() {
		Myaccount.click();
	}
	
	public void clickLogin() {
		Login.click();
	}
	
	public static void enterEmail(String emailname) {
		email.clear();
		email.sendKeys(emailname);
	}
	
	public static void enterPassword(String passwrd) {
		password.clear();
		password.sendKeys(passwrd);
	}
	
	public static void clickLogibtn() {
		loginBtn.click();
	}
	
	public static void clickRegister() {
		registerbtn.click();
	}

}
