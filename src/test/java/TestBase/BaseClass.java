package TestBase;


import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.ResourceBundle;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager; //for logger
import org.apache.logging.log4j.Logger; //for logger
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

//import io.github.bonigarcia.wdm.WebDriverManager;


public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties prop;
	
	@BeforeClass(groups={"Sanity","Regression","Master","Datadriven"})
	@Parameters({"os","browser"})
	public void setup( String os, String br) throws IOException, InterruptedException{
		
		//loading config.properties file
		FileReader fis = new FileReader("C:\\Users\\Shree\\eclipse-workspace\\SeleniumFrameworkDesign\\src\\test\\resource\\config.properties");
		 prop=new Properties();
		prop.load(fis);
	
		logger=LogManager.getLogger(this.getClass());//Log4j
//		if(br.equals("chrome")) {
//			driver=new ChromeDriver();
//		}
//		else if(br.equals("firefox")) {
//			driver = new FirefoxDriver();
//		}
//		else if(br.equals("edge")) {
//			driver = new EdgeDriver();
//		}
//		else {
//			System.out.println("Invalid browser name");
//			driver.quit();
//		}
		
		
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote")){
			
			DesiredCapabilities cap= new DesiredCapabilities();
			
			//os
			if(os.equalsIgnoreCase("windows")) {
				
				cap.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("mac")){
			
				cap.setPlatform(Platform.MAC);
			}
			else {
				System.out.println("No matching os");
				return;
			}
			
			//browser
			switch(br.toLowerCase()) {
			case "chrome": cap.setBrowserName("chrome"); break;
			case "edge": cap.setBrowserName("MICROSOFTEDGE"); break;
			case "firefox": cap.setBrowserName("firefox"); break;
			default: 	System.out.println("No matching browser"); return;
			}
			
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cap);
			
			
			
		}
		
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("local")){
		
		switch(br.toLowerCase())
		{
		case "chrome": driver=new ChromeDriver(); break;
		case "firefox": driver = new FirefoxDriver(); break;
		case "edge": driver = new EdgeDriver();break;
		default : System.out.println("Invalid browser name"); return;
		
		}
		}
		
		
		
		
		driver.manage().deleteAllCookies();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(2000);
	//	driver.get(prop.getProperty("appURL1"));
		driver.get(prop.getProperty("appURL1"));
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups={"Sanity","Regression","Master","Datadriven"})
	public void tearDown()
	{
		driver.close();
	}
	
	public String randomNumber() {
		String generatedNumber=RandomStringUtils.randomNumeric(10);
		return generatedNumber;
	}
	
	public String randomString() {
		
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomAlphanumeric() {
		String generatedAlphanumberic=RandomStringUtils.randomAlphanumeric(10);
		return generatedAlphanumberic;
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File source = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String destination = System.getProperty("user.dir") + "\\Screenshot\\" + tname + "_" + timeStamp + ".png";

		try {
			FileUtils.copyFile(source, new File(destination));
		} catch (Exception e) {
			e.getMessage();
		}
		return destination;

	}
}
