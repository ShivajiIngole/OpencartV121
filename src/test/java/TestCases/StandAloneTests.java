//package TestCases;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.List;
//
//import org.junit.Assert;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//import org.testng.annotations.Test;
//
//import PageObjects.LandingPage;
//import PageObjects.MyCart;
//import PageObjects.ProductCatalog;
//import TestBase.BaseTest;
//
//public class StandAloneTests extends BaseTest{
//
//	@Test
//	public void SubmitOrder() throws InterruptedException, IOException {
//		
//		// TODO Auto-generated method stub
//String productName = "ADIDAS ORIGINAL";
//	
//		LandingPage lp= launchApplication();
//		lp.loginApplication("shivaji.ingole1234@gmail.com","$Shivaji@1996");
//		ProductCatalog pl = new ProductCatalog(driver);
//		List <WebElement>productsList=pl.getProductList();
//		pl.addProductToCart(productName);
//		
//	MyCart mc = new MyCart(driver);
//	mc.checkOut();
//	mc.ListOfAddToCartItem(productName);
//	Assert.assertTrue("Item added successfully into cart", true);
//	driver.findElement(By.xpath("//button[normalize-space()='Checkout']")).click();
//	
//	Thread.sleep(3000);
//	WebElement dropdownDate= driver.findElement(By.xpath("//body//app-root//select[1]"));
//	Select select = new Select(dropdownDate);
//	select.selectByVisibleText("03");
//	
//	
//	WebElement dropdownMonth= driver.findElement(By.xpath("//body//app-root//select[2]"));
//	Select select2 = new Select(dropdownMonth);
//	select2.selectByVisibleText("27");
//	
//	
//	driver.findElement(By.xpath("//div[@class='payment__cc']//div[2]//input[1]")).sendKeys("345");
//	
//	
//	driver.findElement(By.xpath("//div[@class='payment__info']//div[3]//div[1]//input[1]")).sendKeys("Shivaji Ingole");
//	
//	
//	driver.findElement(By.xpath("//input[@name='coupon']")).sendKeys("12345654321");
//	
//	
//
//	Thread.sleep(3000);
//	driver.findElement(By.xpath("//button[normalize-space()='Apply Coupon']")).click();
//	
//	Thread.sleep(3000);
//	driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");
//	
//	Thread.sleep(3000);
//List<WebElement>selectCountry=driver.findElements(By.xpath("//section[@class='ta-results list-group ng-star-inserted']/button/span"));
//	
//	
//	for(WebElement country:selectCountry) {
//		
//		if(country.getText().equals("India")) {
//			country.click();
//		}
//	}
//	
//	
//	driver.findElement(By.xpath("//a[normalize-space()='Place Order']")).click();
//	
//	Thread.sleep(3000);
//	String SuccessMessage=driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText();
//	
//
//	Thread.sleep(3000);
//	if(SuccessMessage.equalsIgnoreCase("Thankyou for the order.")) {
//		Assert.assertTrue(true);
//	}else {
//		Assert.assertTrue("Order not place succesfully", false);
//	}
//		
//	String orderID =driver.findElement(By.xpath("//label[@class='ng-star-inserted']")).getText();
//	
//	String OriginalID=orderID.replace("|", "").trim();
//	
//	System.out.println("Order ID : "+OriginalID);
//	
//	}	
//	
//		
//		
//		
//		
//		
//	}
//
//
