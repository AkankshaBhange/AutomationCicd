package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import framework.LoginPage;
import framework.Products;

public class LoginTest {
	
	
	public static void main(String[] args)
	{
	
		
	WebDriver driver=new ChromeDriver();
	
	LoginPage login=new LoginPage(driver);
	login.url();
	login.loginpageaction("user99@mailinator.com", "Pass@123");

	
	
	
	

}
}