package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;

public class TC002_loginIntoAccountTest extends BaseClass {

	
	@Test(groups= {"Sanity","Master"})
	public void loginIntoAccount() {
		logger.info("***** Starting loginIntoAccountTest *******");
		
		LoginPage lp = new LoginPage(driver);
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLoginDP();
		lp.enterUserName(prop.getProperty("Username"));
		lp.password(prop.getProperty("Password"));
		lp.clickLogin();
		System.out.println("Login successfully");
		MyAccountPage myacc = new MyAccountPage(driver);
		String LoginMesg = myacc.VerifyMyAccountTitle();
		logger.info("******** Validating expected message ******");
		Assert.assertEquals(LoginMesg, "My Account");
		
		if(LoginMesg.equals("My Account")) {
			
			Assert.assertTrue(true);
			
			
		}
		else {
			logger.error("Test failed..");
			logger.debug("Debug log");
			Assert.assertTrue(false);
		}
		
logger.info("Finished TC002_loginIntoAccountTest");
	}
	
}
