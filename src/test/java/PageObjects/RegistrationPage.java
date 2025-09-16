package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {
	
	
	public RegistrationPage(WebDriver driver){
		
		super(driver);
		
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement firstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement emailID;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement pwd;
	
	@FindBy(xpath="//input[@type='checkbox' and @name='agree']")
	WebElement privacyPolicy;
	
	@FindBy(xpath="//button[normalize-space()='Continue']")
	WebElement submit_btn;
	
	@FindBy(xpath="//h1[normalize-space()='Register Account']")
	WebElement regTitle;
	
	@FindBy(xpath="//div[@id=\"content\"]/h1")
	WebElement confmsg;
	
	public void setFirstName(String fname) {
		firstName.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		lastName.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		emailID.sendKeys(email);
	}
	
	public void setPassword(String password) {
		pwd.sendKeys(password);
	}
	
	public void clickPrivacyPolicy() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", privacyPolicy);

		//privacyPolicy.click();
	}
	
	public void clickSubmit() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", submit_btn);
		//submit_btn.click();
	}
	
	public String getConfirmationMessage() {
		
		return confmsg.getText();
	}

}
