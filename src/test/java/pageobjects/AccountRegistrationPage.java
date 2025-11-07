package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement firstName;
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement lastName;
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement eMail;
	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement telephone;
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement password;
	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement passwordConfirm;
	@FindBy(xpath = "//label[normalize-space()='Yes']")
	WebElement newsletter;
	@FindBy(xpath = "//input[@name='agree']")
	WebElement agree;
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continuebtn;
	@FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
	WebElement confirmationmsg;

	public void setfirstName(String fname) {
		firstName.sendKeys(fname);
	}

	public void setlastName(String lname) {
		lastName.sendKeys(lname);
	}

	public void seteMail(String email) {
		eMail.sendKeys(email);
	}

	public void settelephone(String phone) {
		telephone.sendKeys(phone);
	}

	public void setpassword(String pwd) {
		password.sendKeys(pwd);
	}

	public void setconfirmpassword(String pwd) {
		passwordConfirm.sendKeys(pwd);
	}

	public void clickonnewsletter() {
		newsletter.click();
	}

	public void clickonagree() {
		agree.click();
	}

	public void clickoncontinuebutton() {
		continuebtn.click();
	}

	public boolean getconfirmationmsg() {
		boolean status = confirmationmsg.isDisplayed();
		return status;
	}
}