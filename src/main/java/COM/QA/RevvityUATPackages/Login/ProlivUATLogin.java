package COM.QA.RevvityUATPackages.Login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class ProlivUATLogin 
{
	@FindBy(xpath = "//input[@name='username']")
	@CacheLookup
	public WebElement UsernameProliv;
	
	@FindBy(xpath = "//input[@name='password']")
	@CacheLookup
	public WebElement PasswordProliv;
	
	@FindBy(xpath = "//button[@type='submit']")
	@CacheLookup
	public WebElement SignInProliv;
	
	public ProlivUATLogin(WebDriver webDriver) 
	{
		super();

    }
}
