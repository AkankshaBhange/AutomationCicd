package framework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends ReusableMethods{
	
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
	
	
	
	@FindBy(id="userEmail")
	WebElement username;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	
	@FindBy(id="login")
	WebElement login;
	
	
	public  void loginpageaction(String name,String pass)
	{
		username.sendKeys(name);
		password.sendKeys(pass);
		login.click();
		
	}

	public void url()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	
	
	
	
	

}
