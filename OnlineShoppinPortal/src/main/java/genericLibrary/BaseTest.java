package genericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import pomRepository.LoginPage;
import pomRepository.WelcomePage;

public class BaseTest implements IautoConstant {
    
	public static WebDriver driver;
	
	@BeforeClass
	public void browserSetup() throws IOException
	{
		Flib flib = new Flib();
		String browserValue = flib.readPropertyData(PROP_PATH_MAIN, "chrome");
		String url = flib.readPropertyData(PROP_PATH_MAIN, "url");
		
		if(browserValue.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if (browserValue.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else
		{
			driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		
	}
	
	@BeforeMethod
	public void login() throws EncryptedDocumentException, IOException, InterruptedException
	{
		Flib flib = new Flib();
		String email = flib.readExcelData(EXCEL_PATH_MAIN, VALIDCREDS, 1, 0);
		String password = flib.readExcelData(EXCEL_PATH_MAIN, VALIDCREDS, 1, 1);
		
		WelcomePage wp = new WelcomePage(driver);
		wp.getLoginLink().click();
		
		LoginPage lp = new LoginPage(driver);
		lp.validLogin(email, password);	
	}
	
	@AfterMethod
	public void logout()
	{
		WelcomePage wp = new WelcomePage(driver);
		wp.getLogoutLink().click();
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
}
