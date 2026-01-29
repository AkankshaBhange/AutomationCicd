package framework;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Products extends ReusableMethods {
	
WebDriver driver;
	
	public Products(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
	
	
	@FindBy(css="mb-3")
	List<WebElement> products;
	
	By ProductList=By.cssSelector("mb-3");
	By cart=By.cssSelector(".card-body button:last-of-type");
	By toast=By.cssSelector(".toast-container");
	
	public List<WebElement> list()
	{
		
		waitmethod(ProductList);
		return products;
		
	}
	
	public WebElement getProduct(String productname)
	{
		WebElement pro=products.stream().filter(product-> product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);
		return pro;
	}
	
	public void cart(String productname)
	{
		WebElement pro=getProduct(productname);
		pro.findElement(cart).click();
		waitmethod(toast);
		
	}
	
	
	
	
	

}
