package testPackage;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericLibrary.BaseTest;
import pomRepository.CartPage;
import pomRepository.CellPhonesPage;
import pomRepository.ElectronicsPage;
import pomRepository.WelcomePage;

@Listeners(genericLibrary.MyListener.class)
public class TC_RemoveProduct_002_Test extends BaseTest {

	@Test
	public void removeProductFromCartTC() throws EncryptedDocumentException, IOException, InterruptedException {
		
		WelcomePage wp = new WelcomePage(driver);
        wp.getElectronicsLink().click();
        
        ElectronicsPage ep = new ElectronicsPage(driver); 
        ep.getCellPhonesLink().click();
        
        CellPhonesPage cp = new CellPhonesPage(driver);
        cp.getSmartPhoneAddToCartButton().click();
        
        System.out.println(cp.getProductAddedMsg().getText());
        
        wp.getShoppingCartLink().click();
        
        CartPage scp = new CartPage(driver);
       
        if(scp.getSmartPhoneCartItem().isDisplayed())
        {
        	System.out.println("Product is added to cart");
        }
        
        else
        {
           System.out.println("Product is not added to cart");
        }
	
        
        scp.getSmartPhoneRemoveCheckbox().click();
        scp.getUpdateCartButton().click();
        
        try
        {
            if(scp.getSmartPhoneCartItem().isDisplayed())
            {
        	System.out.println("Product is present in the cart");
            }
        }
        catch(Exception e)
        {
        	System.out.println("Product is removed from the cart");
        }
	}

}
