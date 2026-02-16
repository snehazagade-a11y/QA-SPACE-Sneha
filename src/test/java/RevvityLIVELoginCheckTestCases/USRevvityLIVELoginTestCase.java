package RevvityLIVELoginCheckTestCases;

import java.net.UnknownHostException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import COM.QA.RevvityLIVEPackages.Login.USLIVELogin;
import COM.QA.RevvityPackages.Base.TestBase;

public class USRevvityLIVELoginTestCase extends TestBase
{
	public static WebDriverWait wait;
	 private USLIVELogin UUL;
	 
	  @Test(priority = 0)
	  public void InitializeCall() throws UnknownHostException
	  {
		  initialize();
		  String RevvityUSLIVEURL = prop.getProperty("RevvityUSUATURL");
		  driver.get(RevvityUSLIVEURL);
		  driver.manage().window().maximize();
	      wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  }
	  
	  
	  @Test(priority = 1)
	  public void LoginChennai() throws InterruptedException, UnknownHostException
	  {
		    UUL = PageFactory.initElements(driver, USLIVELogin.class);
			Thread.sleep(3000);
			UUL.UsernameUS.sendKeys("admin");
			UUL.PasswordUS.sendKeys("Perkin@123admin");
	      
			UUL.SignInUS.click();
			Thread.sleep(3000);
			
			driver.close();

	  }
}
