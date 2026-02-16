package COM.QA.RevvityUATPackages.Login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class SwedenUATLogin 
{
	@FindBy(xpath = "//input[@name='username']")
	@CacheLookup
	public WebElement UsernameSweden;
	
	@FindBy(xpath = "//input[@name='password']")
	@CacheLookup
	public WebElement PasswordSweden;
	
	@FindBy(xpath = "//button[@type='submit']")
	@CacheLookup
	public WebElement SignInSweden;
	
	public SwedenUATLogin(WebDriver webDriver) 
	{
		super();

    }
}
