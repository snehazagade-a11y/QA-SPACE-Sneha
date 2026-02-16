package RevvityLIVELoginCheckTestCases;

import java.net.UnknownHostException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import COM.QA.RevvityLIVEPackages.Login.ProlivLIVELogin;
import COM.QA.RevvityPackages.Base.TestBase;

public class PROLIVRevvityLIVELoginTestCase extends TestBase
{
	public static WebDriverWait wait;
	 private ProlivLIVELogin PUL;
	 
	  @Test(priority = 0)
	  public void InitializeCall() throws UnknownHostException
	  {
		  initialize();
		  String RevvityProlivLIVEURL = prop.getProperty("RevvityProlivUATURL");
		  driver.get(RevvityProlivLIVEURL);
		  driver.manage().window().maximize();
	      wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  }
	  
	  
	  @Test(priority = 1)
	  public void LoginChennai() throws InterruptedException, UnknownHostException
	  {
		    PUL = PageFactory.initElements(driver, ProlivLIVELogin.class);
			Thread.sleep(3000);
			PUL.UsernameProliv.sendKeys("admin");
			PUL.PasswordProliv.sendKeys("Perkin@123admin");
	      
			PUL.SignInProliv.click();
			Thread.sleep(3000);
			
			driver.close();

	  }
}
