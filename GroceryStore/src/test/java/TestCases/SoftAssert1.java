package TestCases;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert1 {
  @Test
  public void f() {
	  
	  //soft assert
	  SoftAssert sa=new SoftAssert();
	  System.out.println("Step 1");
	  sa.assertEquals(1, 2,"Numbers are not equal");
	  System.out.println("Step 2");
	  sa.assertTrue(false,"Step 2 failed");
	  sa.assertAll();

  }
}
