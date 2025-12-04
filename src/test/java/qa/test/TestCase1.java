package qa.test;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.LoginPageEvents;
import utils.ElementFetch;

public class TestCase1  extends BaseTest{
	ElementFetch ele= new ElementFetch();
	HomePageEvents homepage = new HomePageEvents();
	LoginPageEvents loginpage= new LoginPageEvents();
  @Test
  public void sampleMethodForEnteringCredntials() 
  {
	  logger.info("sign in into login page");
	  homepage.signInButton();
	  logger.info("verify IF Login Page Is Loaded");
	  loginpage.verifyIFLoginPageIsLoaded();
	  logger.info("verify IF Login credntials is present");
	  loginpage.Entercredntials();
	  
  }
}
