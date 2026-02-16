package RevvityLIVELoginCheckTestCases;

import java.net.UnknownHostException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import COM.QA.RevvityLIVEPackages.Login.IndiaLIVELogin;
import COM.QA.RevvityPackages.Base.TestBase;

public class INDIARevvityLIVELoginTestCase extends TestBase
{
	  public static WebDriverWait wait;
	  private IndiaLIVELogin ILL;
	  
	  @Test(priority = 0)
	  public void InitializeCall() throws UnknownHostException
	  {
		  initialize();
		  String RevvityIndiaLIVEURL = prop.getProperty("RevvityIndiaLIVEURL");
		  driver.get(RevvityIndiaLIVEURL);
		  driver.manage().window().maximize();
	      wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  }
	  
	  
	  @Test(priority = 1)
	  public void LoginChennai() throws InterruptedException, UnknownHostException
	  {
		    ILL = PageFactory.initElements(driver, IndiaLIVELogin.class);
			Thread.sleep(3000);
			ILL.UsernameChennai.sendKeys("admin");
			ILL.PasswordChennai.sendKeys("Perkin@123admin");
	      
			ILL.SignInChennai.click();
			Thread.sleep(3000);
			
			driver.close();

	  }
}
