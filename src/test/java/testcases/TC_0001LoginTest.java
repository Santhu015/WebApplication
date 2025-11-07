package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;
import testbase.BaseClass;

public class TC_0001LoginTest extends BaseClass {

	@Test(groups={"sanity","master"})
	public void verify_login() {

		HomePage hp = new HomePage(driver);
		hp.clickonmyAccount();
		hp.clickonlogin();

		LoginPage lp = new LoginPage(driver);
		lp.seteMailAddress(p.getProperty("username"));
		lp.setpassword(p.getProperty("password"));
		lp.clickonlogin();

		MyAccountPage accpage = new MyAccountPage(driver);

		boolean status = accpage.ismyaccountexist();

		if (status == true) {
			Assert.assertTrue(true);
		} else {
			Assert.fail();
		}

	}

}
