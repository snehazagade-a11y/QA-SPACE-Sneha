package COM.QA.RevvityLIVEPackages.Login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class IndiaLIVELogin 
{
	@FindBy(xpath = "//input[@name='username']")
	@CacheLookup
	public WebElement UsernameChennai;
	
	@FindBy(xpath = "//input[@name='password']")
	@CacheLookup
	public WebElement PasswordChennai;
	
	@FindBy(xpath = "//button[@type='submit']")
	@CacheLookup
	public WebElement SignInChennai;
	
	public IndiaLIVELogin(WebDriver webDriver) 
	{
		super();

    }
}
