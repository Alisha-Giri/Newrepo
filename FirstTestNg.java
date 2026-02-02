package QA_Class.NewMaven;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class FirstTestNg {
	 @BeforeMethod
	  public void setup() {
		 System.out.println("This is before method");	
		 }

  @Test
  public void testMethod() {
	  System.out.println("This is test method");
  }
 
  @Test
  public void testMethod2() {
	  System.out.println("This is test method2");
  }
  
  @AfterMethod
  public void tearDown() {
	  System.out.println("This is after method");
  }

}
