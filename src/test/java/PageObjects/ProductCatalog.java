package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class ProductCatalog extends AbstractComponents{

	WebDriver driver;
	public ProductCatalog(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="#products b")
	List<WebElement> products;
	
	By productsBy = By.cssSelector("#products b");
	
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cart;
	
	By cartBy = By.xpath("//button[@routerlink='/dashboard/cart']");
	
	@FindBy(xpath="//section[@id='products']//div[@class='row']/div[2]//button[2]")
	WebElement addToCart;
	
	
	
	
	public List<WebElement> getProductList(){
		
		waitForElementToAppear(productsBy);
		
		return products;
				
	}
	
	public void addProductToCart(String productName) {
		
		for(WebElement product:products) {
			System.out.println(product.getText());
		if(product.getText().equalsIgnoreCase(productName)) {
			addToCart.click();
			break;
		}
		}	
		
		waitForElementToAppear(cartBy);
		cart.click();
	}
	
	
}
