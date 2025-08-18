package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviserSample {
	
	WebDriver driver;
	@Test(dataProvider = "logindata")
	  
	 public void login(String username,String password) {
		  WebDriver driver=new ChromeDriver();
		  driver.get("https://groceryapp.uniqassosiates.com/admin/login");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
			WebElement txtUsername=driver.findElement(By.xpath("//input[@name='username']"));
			txtUsername.sendKeys(username);
			WebElement txtPass=driver.findElement(By.xpath("//input[@name='password']"));
			txtPass.sendKeys(password);
		  
	  
	  
  }
  @DataProvider(name="logindata")
  public Object[][] getData()
  {
	  return new Object[][] {
		  {"admin","admin"},
		  {"user2","user2"},
		  {"user3","user3"}
	  };
  }

}

