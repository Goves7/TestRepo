package pomRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	//Declaration
	@FindBy(id="gender-male") private WebElement maleRadioButton;
	@FindBy(id="gender-female") private WebElement femaleRadioButton;
	@FindBy(id="FirstName") private WebElement firstNameTB;
	@FindBy(id="LastName") private WebElement lastNameTB;
	@FindBy(id="Email") private WebElement registerEmailTB;
	@FindBy(id="Password")private WebElement registerPasswordTB;
	@FindBy(id="ConfirmPassword") private WebElement confirmPasswordTB;
	@FindBy(id="register-button") private WebElement registerButton;
	
	//Initialization
	public RegisterPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	
	// Utilization
	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}

	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}

	public WebElement getFirstNameTB() {
		return firstNameTB;
	}

	public WebElement getLastNameTB() {
		return lastNameTB;
	}

	public WebElement getRegisterEmailTB() {
		return registerEmailTB;
	}

	public WebElement getRegisterPasswordTB() {
		return registerPasswordTB;
	}

	public WebElement getConfirmPasswordTB() {
		return confirmPasswordTB;
	}

	public WebElement getRegisterButton() {
		return registerButton;
	}
	
	
}
