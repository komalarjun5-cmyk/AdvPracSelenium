package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	public CartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[text()='Sauce Labs Backpack']")
	private WebElement invertoryItem;
	
	@FindBy(id="react-burger-menu-btn")
	private WebElement burgerIcon;
	
	@FindBy(id="logout_sidebar_link")
	private WebElement logout;
	
	public WebElement getInvertoryItem() {
		return invertoryItem;
	}

	public WebElement getBurgerIcon() {
		return burgerIcon;
	}

	public WebElement getLogout() {
		return logout;
	}
	
	
	
	

}
