package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(className="inventory_item_name")
	private WebElement prodname;
	
	@FindBy(id="add-to-cart")
	private WebElement addCart;
	
	@FindBy(className="shopping_cart_link")
	private WebElement cart;

	public WebElement getProdname() {
		return prodname;
	}

	public WebElement getAddCart() {
		return addCart;
	}

	public WebElement getCart() {
		return cart;
	}
	

}
