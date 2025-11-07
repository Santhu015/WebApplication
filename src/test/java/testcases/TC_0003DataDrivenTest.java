package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;
import testbase.BaseClass;
import utilities.DataProviders;

public class TC_0003DataDrivenTest extends BaseClass {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "datadriven")
	public void verify_datadriven(String username, String pwd, String exp) {

		HomePage hp = new HomePage(driver);
		hp.clickonmyAccount();
		hp.clickonlogin();

		LoginPage lp = new LoginPage(driver);
		lp.seteMailAddress(username);
		lp.setpassword(pwd);
		lp.clickonlogin();

		MyAccountPage accpage = new MyAccountPage(driver);
		boolean targetpage = accpage.ismyaccountexist();

		if (exp.equalsIgnoreCase("Valid")) {
			if (targetpage == true) {
				accpage.clickonlogout();
				accpage.clickonlogin();
				Assert.assertTrue(true);
			} else {
				Assert.fail();
			}
		}

		if (exp.equalsIgnoreCase("Not Valid")) {
			if (targetpage == true) {
				accpage.clickonlogout();
				accpage.clickonlogin();
				Assert.fail();
			} else {
				Assert.assertTrue(true);
			}
		}

	}

}
