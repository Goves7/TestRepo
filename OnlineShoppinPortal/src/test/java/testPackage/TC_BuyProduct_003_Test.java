package testPackage;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericLibrary.BaseTest;
import genericLibrary.Flib;
import genericLibrary.SelectUtility;
import pomRepository.CartPage;
import pomRepository.CellPhonesPage;
import pomRepository.CheckoutPage;
import pomRepository.ElectronicsPage;
import pomRepository.WelcomePage;

@Listeners(genericLibrary.MyListener.class)
public class TC_BuyProduct_003_Test extends BaseTest {

	@Test
	public void buyProductTC() throws IOException, InterruptedException {

		Flib flib = new Flib();

		WelcomePage wp = new WelcomePage(driver);
		wp.getElectronicsLink().click();
		Thread.sleep(1000);;

		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getCellPhonesLink().click();
		Thread.sleep(1000);
		
		CellPhonesPage cp = new CellPhonesPage(driver);
		cp.getSmartPhoneAddToCartButton().click();
		Thread.sleep(1000);

		System.out.println(cp.getProductAddedMsg().getText());

		wp.getShoppingCartLink().click();

		CartPage scp = new CartPage(driver);

		if (scp.getSmartPhoneCartItem().isDisplayed()) {
			System.out.println("Product is added to cart");
		}

		else {
			System.out.println("Product is not added to cart");
		}

		scp.getSmartPhoneRemoveCheckbox().click();
		Thread.sleep(1000);
		scp.getTermsOfServicesCheckbox().click();
		Thread.sleep(1000);
		scp.getCheckoutButton().click();
		Thread.sleep(1000);

		String city = flib.readExcelData(EXCEL_PATH_TEST, BUY_PRODUCT_DETAILS, 1, 0);
		String address1 = flib.readExcelData(EXCEL_PATH_TEST, BUY_PRODUCT_DETAILS, 1, 1);
		String pincode = flib.readNumericData(EXCEL_PATH_TEST, BUY_PRODUCT_DETAILS, 1, 2);
		String mob = flib.readNumericData(EXCEL_PATH_TEST, BUY_PRODUCT_DETAILS, 1, 3);

		SelectUtility su = new SelectUtility();
		String random = su.random();
		String contactNo = mob + random;

		CheckoutPage cop = new CheckoutPage(driver);
		Thread.sleep(1000);
		cop.buyProductMethod(city, address1, pincode, contactNo);
	}

}
