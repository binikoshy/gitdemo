package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;




public class LoginPage 
{
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);//page factory work only with this code
	}
	@FindBy(name="username")
	WebElement usernme;
	
	@FindBy(name="password")
	WebElement psw;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement submitbtn;
	
	public void login3(String usernme3,String pssword3)
	{
		usernme.sendKeys(usernme3);
		psw.sendKeys(pssword3);
		submitbtn.click();
		
		
		
	}
		
	

}
