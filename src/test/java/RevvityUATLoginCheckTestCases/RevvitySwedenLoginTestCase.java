package RevvityUATLoginCheckTestCases;

import java.net.UnknownHostException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import COM.QA.RevvityPackages.Base.TestBase;
import COM.QA.RevvityUATPackages.Login.SwedenUATLogin;

public class RevvitySwedenLoginTestCase extends TestBase
{
	 public static WebDriverWait wait;
	 private SwedenUATLogin SUL;
	 
	 @Test(priority = 0)
	  public void InitializeCall() throws UnknownHostException
	  {
		  initialize();
		  String RevvitySwedenUATURL = prop.getProperty("RevvitySwedenUATURL");
		  driver.get(RevvitySwedenUATURL);
		  
		  driver.manage().window().maximize();
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  }
	 
	 @Test(priority = 1)
	  public void LoginSweden() throws InterruptedException, UnknownHostException
	  {
		    SUL = PageFactory.initElements(driver, SwedenUATLogin.class);
			Thread.sleep(3000);
			SUL.UsernameSweden.sendKeys("ehr");
			SUL.PasswordSweden.sendKeys("Perkin@123ehr");
	      
			SUL.SignInSweden.click();
			Thread.sleep(3000);
			
			driver.close();

	  }
}
