//package TestBase;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Properties;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import PageObjects.LandingPage;
//
//public class BaseTest {
//
//	public WebDriver driver;
//	public WebDriver initializerDriver() throws IOException {
//		
//		Properties prop= new Properties();
//		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//Resources//GlobalData.properties");
//		prop.load(fis);
//		String browserName=prop.getProperty("browser");
//		
//		
//		if(browserName.equals("chrome")) {
//			
//		driver  = new ChromeDriver();
//			
//			
//		}
//		else if(browserName.equals("FB")) {
//			
//			
//		}
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		return driver;
//	
//	}
//		
//		public LandingPage launchApplication() throws IOException{
//			driver=	initializerDriver();
//			LandingPage lp = new LandingPage(driver);
//			lp.goTo();
//			
//			return lp;
//			
//			
//		}
//		
//		
//		
//		
//		
//		
//		
//	}
