package TestCase;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import GenericUtilities.ExcelUtility;
import GenericUtilities.PropFileUtility;
import GenericUtilities.WebDriverUtility;
import POM.CartPage;
import POM.LoginPage;
import POM.ProductPage;

public class AddProdToCart2 {

	
	public static void main(String[] args) throws Throwable {
		PropFileUtility putil=new PropFileUtility();
		ExcelUtility eutil=new ExcelUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
		String BROWSER = putil.toReadDataFromPropFile("Browser");
		String URL = putil.toReadDataFromPropFile("Url");
		String USERNAME = putil.toReadDataFromPropFile("Username");
		String PASSWORD = putil.toReadDataFromPropFile("Password");
		
		WebDriver driver=null;
		if(BROWSER.equals("Edge"))
		{
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("Chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		driver.manage().window().maximize();
		wutil.waitForPageLoad(driver);
		driver.get(URL);
		
		//login
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPw().sendKeys(PASSWORD);
		lp.getLgnbtn().click();

		
	 String prodName = eutil.toReadExcelData("Project", 1, 2);
		
		//add prod to cart
		ProductPage pp=new ProductPage(driver);
		CartPage cp=new CartPage(driver);
		
		pp.getProdname().click();
		pp.getAddCart().click();
		pp.getCart().click();
		
		//validation
		String cartItem = cp.getInvertoryItem().getText();
		
		if(cartItem.equals(prodName))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
		//logout
		
		cp.getBurgerIcon().click();;
		cp.getLogout().click();
		Thread.sleep(2000);
		driver.quit();
	}

}
