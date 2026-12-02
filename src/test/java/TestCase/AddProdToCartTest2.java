package TestCase;

import org.testng.annotations.Test;

import BaseClass.BaseClass1;
import GenericUtilities.ExcelUtility;
import POM.CartPage;
import POM.ProductPage;

public class AddProdToCartTest2 extends BaseClass1 {
	
		ExcelUtility eutil=new ExcelUtility();
		@Test(groups="regression")
		public void toaddprodTest() throws Throwable
		{
	   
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
		
	}

}
