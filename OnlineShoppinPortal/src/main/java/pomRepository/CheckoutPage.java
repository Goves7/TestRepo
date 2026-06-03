package pomRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericLibrary.SelectUtility;

public class CheckoutPage {

	// Declaration
	@FindBy(id = "BillingNewAddress_CountryId")private WebElement billingAddressCountryDD;
	@FindBy(id="BillingNewAddress_City") private WebElement cityTB;
	@FindBy(id="BillingNewAddress_Address1") private WebElement address1TB;
	@FindBy(id = "BillingNewAddress_ZipPostalCode")private WebElement pincodeTB;
	@FindBy(id = "BillingNewAddress_PhoneNumber")private WebElement phoneNoTB;
	@FindBy(xpath = "//input[@onclick='Billing.save()']")private WebElement billingAddressContinueButton;
	@FindBy(xpath = "//input[@onclick='Shipping.save()']") private WebElement shippingAddressContinueButton;
	@FindBy(xpath = "//input[@onclick='ShippingMethod.save()']")private WebElement shippingMethodContinueButton;
	@FindBy(xpath = "//input[@onclick='PaymentMethod.save()']")private WebElement paymentMethodContinueButton;
	@FindBy(xpath = "//input[@onclick='PaymentInfo.save()']")private WebElement paymentInfoContinueButton;
	@FindBy(xpath = "//input[@onclick='ConfirmOrder.save()']")private WebElement confirmOrderConfirmButton;
    @FindBy(id = "billing-address-select") private WebElement oldAddressDD;
	
	//Initialization
	public CheckoutPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	
	// Utilization
	public WebElement getBillingAddressCountryDD() {
		return billingAddressCountryDD;
	}

	public WebElement getCityTB() {
		return cityTB;
	}

	public WebElement getAddress1TB() {
		return address1TB;
	}

	public WebElement getPincodeTB() {
		return pincodeTB;
	}

	public WebElement getPhoneNoTB() {
		return phoneNoTB;
	}

	public WebElement getBillingAddressContinueButton() {
		return billingAddressContinueButton;
	}

	public WebElement getShippingAddressContinueButton() {
		return shippingAddressContinueButton;
	}

	public WebElement getShippingMethodContinueButton() {
		return shippingMethodContinueButton;
	}

	public WebElement getPaymentMethodContinueButton() {
		return paymentMethodContinueButton;
	}

	public WebElement getPaymentInfoContinueButton() {
		return paymentInfoContinueButton;
	}

	public WebElement getConfirmOrderConfirmButton() {
		return confirmOrderConfirmButton;
	}


	public WebElement getOldAddressDD() {
		return oldAddressDD;
	}
	
	// Operational Method
	public void buyProductMethod(String city, String address1, String pincode, String phoneNo) throws InterruptedException
	{
		
		SelectUtility su = new SelectUtility();
		try
		{
		   if(oldAddressDD.isDisplayed()) 
		   {
			su.selectByVisibleText(oldAddressDD, "New Address");
		   }
		}
		catch(Exception e)
		{
			su.selectByVisibleText(billingAddressCountryDD, "India");
		}
		
		su.selectByVisibleText(billingAddressCountryDD, "India");
		
		cityTB.sendKeys(city);
		Thread.sleep(1000);
		address1TB.sendKeys(address1);
		Thread.sleep(1000);
		pincodeTB.sendKeys(pincode);
		Thread.sleep(1000);
		phoneNoTB.sendKeys(phoneNo);
		Thread.sleep(1000);
		billingAddressContinueButton.click();
		Thread.sleep(1000);
		shippingAddressContinueButton.click();
		Thread.sleep(1000);
		shippingMethodContinueButton.click();
		Thread.sleep(1000);
		paymentMethodContinueButton.click();
		Thread.sleep(1000);
		paymentInfoContinueButton.click();
		Thread.sleep(1000);
		confirmOrderConfirmButton.click();
		Thread.sleep(1000);
		
	}
}
