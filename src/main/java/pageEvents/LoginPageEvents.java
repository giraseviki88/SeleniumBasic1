package pageEvents;

import org.testng.Assert;

import pageObject.LoginPageElement;
import utils.ElementFetch;

public class LoginPageEvents {
	ElementFetch ele= new ElementFetch();
	public void verifyIFLoginPageIsLoaded()
	{
		Assert.assertTrue(ele.getWebElements("XPATH", LoginPageElement.LoginText).size()>1,"Element not Found");
	}
	public void Entercredntials()
	{
		ele.getWebElement("XPATH", LoginPageElement.emailAddress).sendKeys("rmishra@gmail.com");
		ele.getWebElement("XPATH", LoginPageElement.PasswordField).sendKeys("rmishra@gmail.com");
	}

}
