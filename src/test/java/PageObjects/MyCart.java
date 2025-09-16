//package PageObjects;
//
//import java.util.List;
//
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//import AbstractComponents.AbstractComponents;
//
//
//public class MyCart extends AbstractComponents {
//	
//	
//	WebDriver driver;
//	public MyCart(WebDriver driver) {
//		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver, this);
//	}
//	
//	
//	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
//	WebElement cart;
//	
//	By cartBy = By.xpath("//button[@routerlink='/dashboard/cart']");
//	
//	
//	By orderItemBy = By.cssSelector(".cartSection h3");
//	
//
//	@FindBy(css=".cartSection h3")
//	List<WebElement> orderItem;
//	
//	
//	
//	public void checkOut() throws InterruptedException {
//		
//		waitForElementToAppear(cartBy);
//		cart.click();
//	}
//	
//	public List<WebElement> getAllItem(){
//		
//		waitForElementToAppear(orderItemBy);
//		
//		return orderItem;
//	}
//	
//	public boolean ListOfAddToCartItem(String productName) {
//		boolean flag = false;
//for(WebElement myCart:orderItem) {
//			
//			if(myCart.getText().equals(productName)){
//				flag = true;
//				System.out.println("Product added into cart successfully");
//			}
//		}
//return flag;
//	}
//	
//
//}
