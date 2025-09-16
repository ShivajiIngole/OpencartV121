package TestCases;


import org.testng.Assert;
import org.testng.annotations.Test;


import PageObjects.HomePage;
import PageObjects.RegistrationPage;
import TestBase.BaseClass;



public class TC001_RegistrationTest extends BaseClass {
	
	
	
	@Test(groups={"Regression","Master"})
	public void Verify_Acoount_Registration() throws InterruptedException {
		logger.info("***** Starting TC001_RegistrationTest *******");
		try {
		HomePage hp = new HomePage(driver);	
		Thread.sleep(3000);
		hp.clickMyAccount();
	logger.info("***** Clicking on My account link*******");
	Thread.sleep(2000);
		hp.clickRegistration();
		logger.info("***** Clicking on Registration link *******");
		RegistrationPage rp = new RegistrationPage(driver);
	logger.info("***** Entering Customer details *******");
	Thread.sleep(2000);
		rp.setFirstName(randomString().toUpperCase());
		rp.setLastName(randomString());
		rp.setEmail(randomString()+"@gmail.com");
		String password = randomAlphanumeric();
		rp.setPassword(password);
		Thread.sleep(2000);
		rp.clickPrivacyPolicy();
		Thread.sleep(2000);
		rp.clickSubmit();
		Thread.sleep(2000);
		//hello
		logger.info("******** Validating expected message ******");
		String confmsg = rp.getConfirmationMessage();
		if(confmsg.equals("Your Account Has Been Created!")) {
			
			Assert.assertTrue(true);
			
			
		}
		else {
			logger.error("Test failed..");
			logger.debug("Debug log");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Test Passed");
		}
		catch(Exception e){
			Assert.fail();
			
		}	
		logger.info("Finished TC001_RegistrationTest");
	}
	
	
	
	

}
