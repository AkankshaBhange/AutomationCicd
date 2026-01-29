package tests;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import framework.LoginPage;
import framework.Products;

public class ProductTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		String productName="ZARA COAT 3";
		WebDriver driver=new ChromeDriver();
		
		LoginPage login=new LoginPage(driver);
		login.url();
		login.loginpageaction("user99@mailinator.com", "Pass@123");

		
		Products prod=new Products(driver);
		
		List<WebElement> getlist=prod.list();
		
		prod.getProduct(productName);
		prod.cart(productName);
		
	}

}
