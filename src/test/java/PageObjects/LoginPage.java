package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

public LoginPage(WebDriver driver){
		
		super(driver);
	}
	
	
	@FindBy (xpath="//input[@id='input-email']")
	WebElement emailID;
	
	
	@FindBy (xpath="//input[@id='input-password']")
	WebElement password;
	
	@FindBy (xpath="//button[normalize-space()='Login']")
	WebElement login_Btn;
	
	
	
	
	public void enterUserName(String username) {
		emailID.sendKeys(username);
	}
	public void password(String pwd) {
		password.sendKeys(pwd);
	}
	public void clickLogin() {
		login_Btn.click();
	}
	
	
	
}
