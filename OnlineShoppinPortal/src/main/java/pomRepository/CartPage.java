package pomRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	// Declaration
	@FindBy(xpath = "//th[contains(text(),'Product(s)')]/../../..//a[text()='Smartphone']")
	private WebElement smartPhoneCartItem;
    
	@FindBy(xpath = "//th[contains(text(),'Product(s)')]/../../..//a[text()='Smartphone']/../..//input[@name='removefromcart']")
    private WebElement smartPhoneRemoveCheckbox;
	
	@FindBy(name = "updatecart") private WebElement updateCartButton;
	@FindBy(name = "continueshopping") private WebElement continueShoppingButton;
	@FindBy(id = "termsofservice") private WebElement termsOfServicesCheckbox;
	@FindBy(id = "checkout")private WebElement checkoutButton;
	
	
	// Initialization
	public CartPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	// Utilization
	public WebElement getSmartPhoneCartItem() {
		return smartPhoneCartItem;
	}

	public WebElement getSmartPhoneRemoveCheckbox() {
		return smartPhoneRemoveCheckbox;
	}

	public WebElement getUpdateCartButton() {
		return updateCartButton;
	}

	public WebElement getContinueShoppingButton() {
		return continueShoppingButton;
	}

	public WebElement getTermsOfServicesCheckbox() {
		return termsOfServicesCheckbox;
	}

	public WebElement getCheckoutButton() {
		return checkoutButton;
	}
	
	
	
}
