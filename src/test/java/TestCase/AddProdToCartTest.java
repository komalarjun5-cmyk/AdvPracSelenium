package TestCase;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClass.BaseClass1;
import GenericUtilities.ExcelUtility;
import POM.CartPage;
import POM.ProductPage;

@Listeners(ListnerUtility.ListnerImplimentation.class)
public class AddProdToCartTest extends BaseClass1 {

	
		ExcelUtility eutil=new ExcelUtility();
		@Test(groups="smoke")
		public void toaddprodTest() throws Throwable
		{
	   
		String prodName = eutil.toReadExcelData("Project", 1, 2);
		
		//add prod to cart
		ProductPage pp=new ProductPage(driver);
		CartPage cp=new CartPage(driver);
		
		pp.getProdname().click();
		pp.getAddCart().click();
		pp.getCart().click();
		
		//Assert.fail("Testing screenShot");
		
		//validation
		String cartItem = cp.getInvertoryItem().getText();
		Assert.assertEquals(cartItem, prodName);
		
	}

}
