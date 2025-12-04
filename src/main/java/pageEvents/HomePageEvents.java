package pageEvents;

import pageObject.HomePageElement;
import utils.ElementFetch;

public class HomePageEvents {
	ElementFetch ele = new ElementFetch();
	public void signInButton()
	{    
		ele.getWebElement("XPATH", HomePageElement.signINButtonText);
	}

}
