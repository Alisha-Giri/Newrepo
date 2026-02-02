package QA_Class.NewMaven;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class NewTestNG {
  @Test
  public void f() {
	  System.out.println("This is f test method in newtest");
  }
  @Test
  public void e() {
	  System.out.println("This is e test method in newtest");
  }
  @BeforeClass
  public void beforeClass() {
	  System.out.println("This is before method");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("This is after method");
  }

}
