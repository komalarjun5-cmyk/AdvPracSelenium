package TestngDeno;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class ConfAnnotationTest {
  @Test
  public void Testcase() {
	  Reporter.log("tc",true);
  }
  @BeforeMethod
  public void beforeMethod() {
	  Reporter.log("login",true);
  }

  @AfterMethod
  public void afterMethod() {
	  Reporter.log("logout",true);
  }

  @BeforeClass
  public void beforeClass() {
	  Reporter.log("launching browser",true);
  }

  @AfterClass
  public void afterClass() {
	  Reporter.log("closeing browser",true);
  }

  @BeforeTest
  public void beforeTest() {
	  Reporter.log("pre condition",true);
  }

  @AfterTest
  public void afterTest() {
	  Reporter.log("post condition",true);
  }

  @BeforeSuite
  public void beforeSuite() {
	  Reporter.log("db connection open",true);
  }

  @AfterSuite
  public void afterSuite() {
	  Reporter.log("db connection close",true);
  }

}
