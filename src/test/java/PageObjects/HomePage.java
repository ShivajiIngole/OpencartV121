package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	
	
	public HomePage(WebDriver driver){
		
		
		super(driver);
			
	}
	
	@FindBy (xpath="//li[@class='list-inline-item']//a[@class='dropdown-toggle']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkRegistration;
	
	@FindBy (xpath="//a[@class='dropdown-item'][normalize-space()='Login']")
	WebElement login_dp;
	
	
	public void clickMyAccount() {
		lnkMyAccount.click();
	}
	
	public void clickRegistration() {
		lnkRegistration.click();
	}
	
	public void clickLoginDP() {
		login_dp.click();
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
