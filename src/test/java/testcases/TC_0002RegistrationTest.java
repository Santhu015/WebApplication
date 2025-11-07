package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.AccountRegistrationPage;
import pageobjects.HomePage;
import testbase.BaseClass;

public class TC_0002RegistrationTest extends BaseClass {

	@Test(groups = {"regression","master"})
	public void verify_registration() {

		HomePage hp = new HomePage(driver);
		hp.clickonmyAccount();
		hp.clickonregister();

		AccountRegistrationPage accpage = new AccountRegistrationPage(driver);

		accpage.setfirstName(randomstringgen());
		accpage.setlastName(randomstringgen());
		accpage.seteMail(randomalphanumericgen());
		accpage.settelephone(randomnumericgen());
		String pwd = randomalphanumericgen();
		accpage.setpassword(pwd);
		accpage.setconfirmpassword(pwd);
		accpage.clickonnewsletter();
		accpage.clickonagree();
		accpage.clickoncontinuebutton();

		boolean status = accpage.getconfirmationmsg();
		if (status == true) {
			Assert.assertTrue(true);
		} else {
			Assert.fail();
		}

	}

}
