package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	
public MyAccountPage(WebDriver driver){
		
		super(driver);
	}
	@FindBy (xpath="//h1[normalize-space()='My Account']")
	WebElement MyAccount_Title;
	
	@FindBy (xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logout;
	
	public String VerifyMyAccountTitle() {
		
		return MyAccount_Title.getText();
		
	}
	public boolean isAccountPageExist() {
		return MyAccount_Title.isDisplayed();
	}
	
	public void logout() {
		logout.click();
	}
	
	
	
	
}
