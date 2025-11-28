package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="input-firstname")
	private WebElement fname;
	
	@FindBy(id="input-lastname")
	private WebElement lname;
	
	@FindBy(id="input-email")
	private WebElement email;
	
	@FindBy(id="input-telephone")
	private WebElement telephone;
	
	@FindBy(id="input-password")
	private WebElement password;
	
	@FindBy(id="input-confirm")
	private WebElement confirmpassword;
	
	@FindBy(xpath = "//input[@type='checkbox']")
	private WebElement agree;
	
	@FindBy(xpath = "//input[@type='submit']")
	private WebElement continuebtn;
	
	//action method
	public void enterFname(String firstname) {
		fname.sendKeys(firstname);
	}
	
	public void enterLname(String lastname) {
		lname.sendKeys(lastname);
	}
	
	public void enterEmail(String emailname) {
		email.sendKeys(emailname);
	}
	
	public void enterTele(String mobno) {
		telephone.sendKeys(mobno);
	}
	
	public void enterPass(String pword) {
		password.sendKeys(pword);
	}
	
	public void confirmPass(String conpword) {
		confirmpassword.sendKeys(conpword);
	}
	
	public void clickAgree() {
		agree.click();
	}
	
	public void clickConfirm() {
		continuebtn.click();
	}

}
