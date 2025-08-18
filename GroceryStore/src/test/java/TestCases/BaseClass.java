package TestCases;


import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Parameters;

public class BaseClass {
	  WebDriver driver;
	  Properties pro;
 @BeforeTest
 
 public void beforeTest() throws IOException
 {
	 pro=new Properties();
		
		String filePath=System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
		FileInputStream fc=new FileInputStream(filePath);
		pro.load(fc);
 }
 
	//@BeforeMethod(alwaysRun = true)
	 
 @BeforeMethod() 
    @Parameters("browser")
	  
	  
	public void beforeMethod(String browserName) 
	{
		  System.out.println("Hi");
			
			if (browserName.equals("chrome")) 
			{
			driver = new ChromeDriver();
			}

			else if (browserName.equals("edge")) 
			{
				driver = new EdgeDriver();
		    }
	  
				
			driver.get(pro.getProperty("baseurl"));
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
	  }

  @AfterMethod  
  public void afterMethod() 
     {
	  System.out.println("Bye");
    //  driver.quit();
     }
//  @AfterTest
//  public void afterTest()
//  {
//	  driver.quit();
//  }

}
