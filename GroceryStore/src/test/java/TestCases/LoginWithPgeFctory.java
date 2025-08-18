package TestCases;


import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import pageFactory.LoginPage;

public class LoginWithPgeFctory extends BaseClass {
	
LoginPage lp;
	
	
	 @Test(groups="smoke")
	 public void login() throws IOException 
	 {
	   lp=new LoginPage(driver);
	   lp.login3("admin","admin");
	   File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File("screenshot.png"));
		String actualTitle = driver.findElement(By.linkText("Admin")).getText();
		System.out.println(actualTitle);
		String expectedTitle = "Admin";
       assertEquals(actualTitle, expectedTitle, "Text is not matching");
	    
	 }
	 
	 
	
	
	
	
		
	 
}
