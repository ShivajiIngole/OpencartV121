package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;
import Utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="Datadriven")
	public void Verify_LoginDDT(String email, String password, String exp) {
	
		try {
			
	//HomePage
	LoginPage lp = new LoginPage(driver);
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLoginDP();
	
	//LoginPage
	lp.enterUserName(email);
	lp.password(password);
	lp.clickLogin();

	
	MyAccountPage myacc = new MyAccountPage(driver);
	Thread.sleep(3000);
	boolean TargetPage=myacc.isAccountPageExist();
	
	
	if(exp.equalsIgnoreCase("Valid")) {
		if(TargetPage==true) {
			Assert.assertTrue(true);
			myacc.logout();
		}
		else {
			Assert.assertTrue(false);
		}
		
	}
	
	if(exp.equalsIgnoreCase("Invalid")) {
		if(TargetPage==true) {
			myacc.logout();
			Assert.assertTrue(false);
			
		}
		else {
			Assert.assertTrue(true);
			
		}
		
	}
		}
		catch(Exception e) {
			Assert.fail();
		}
	logger.info("!!!!!!!!!! Finished TC003_LoginDDT !!!!!!!!!!!!!!!!");
	}
	
	
	
	
	
	
	
}
