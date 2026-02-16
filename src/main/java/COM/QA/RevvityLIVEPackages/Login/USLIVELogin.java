package COM.QA.RevvityLIVEPackages.Login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class USLIVELogin 
{

	@FindBy(xpath = "//input[@name='username']")
	@CacheLookup
	public WebElement UsernameUS;
	
	@FindBy(xpath = "//input[@name='password']")
	@CacheLookup
	public WebElement PasswordUS;
	
	@FindBy(xpath = "//button[@type='submit']")
	@CacheLookup
	public WebElement SignInUS;
	
	public USLIVELogin(WebDriver webDriver) 
	{
		super();

    }

}
