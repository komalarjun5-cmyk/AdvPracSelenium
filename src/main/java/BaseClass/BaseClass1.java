package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import GenericUtilities.PropFileUtility;
import GenericUtilities.WebDriverUtility;
import POM.CartPage;
import POM.LoginPage;


public class BaseClass1 {
	public WebDriver driver=null;
	public static WebDriver sdriver=null;//listner
	public PropFileUtility putil=new PropFileUtility();
	
	 @Test(groups = {"smoke","regression"})
	  public void Testcase() {
		  Reporter.log("tc",true);
	  }
	 
	  @BeforeClass(groups = {"smoke","regression"})
	  public void beforeClass() throws Throwable {
		  
		  String BROWSER = putil.toReadDataFromPropFile("Browser");
		  
		  if(BROWSER.equals("Edge"))
			{
				driver=new EdgeDriver();
			}
			else if(BROWSER.equals("Chrome"))
			{
				driver=new ChromeDriver();
				
			}
			else if(BROWSER.equals("Firebox"))
			{
				driver=new FirefoxDriver();
			}
		  Reporter.log("launching browser",true);
	  }

	  @BeforeMethod(groups = {"smoke","regression"})
	  public void beforeMethod() throws Throwable {
		  WebDriverUtility wutil=new WebDriverUtility();
		  
		 String URL = putil.toReadDataFromPropFile("Url");
		 String USERNAME = putil.toReadDataFromPropFile("Username");
		 String PASSWORD = putil.toReadDataFromPropFile("Password");
		 
		 driver.manage().window().maximize();
			wutil.waitForPageLoad(driver);
			driver.get(URL);
			
			LoginPage lp=new LoginPage(driver);
			lp.getUn().sendKeys(USERNAME);
			lp.getPw().sendKeys(PASSWORD);
			lp.getLgnbtn().click();
			
			Reporter.log("login",true);
	  }

	  @AfterMethod(groups = {"smoke","regression"})
	  public void afterMethod()  
	  {
		  
		  CartPage cp=new CartPage(driver);

		  cp.getBurgerIcon().click();;
			cp.getLogout().click();
		  Reporter.log("logout",true);
	  }

	 @AfterClass(groups = {"smoke","regression"})
	  public void afterClass() {
		  driver.quit();
		  
		  Reporter.log("closing browser",true);
	  }

}
