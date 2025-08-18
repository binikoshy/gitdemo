package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;


public class HardAssert {
  @Test
  public void f() {
	  
	//hard assert
	  System.out.println("Step 1");
	  Assert.assertEquals(1, 2,"Numbers are not equal");
	  System.out.println("Step 2");
	  System.out.println("Step2 will not execute");
  
  
  }
}
