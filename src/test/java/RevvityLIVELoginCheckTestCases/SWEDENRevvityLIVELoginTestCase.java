package RevvityLIVELoginCheckTestCases;

import java.net.UnknownHostException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import COM.QA.RevvityLIVEPackages.Login.SwedenLIVELogin;
import COM.QA.RevvityPackages.Base.TestBase;

public class SWEDENRevvityLIVELoginTestCase extends TestBase
{
		 public static WebDriverWait wait;
		 private SwedenLIVELogin SUL;
		 
		 @Test(priority = 0)
		  public void InitializeCall() throws UnknownHostException
		  {
			  initialize();
			  String RevvitySwedenLIVEURL = prop.getProperty("RevvitySwedenUATURL");
			  driver.get(RevvitySwedenLIVEURL);
			  
			  driver.manage().window().maximize();
		        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  }
		 
		 @Test(priority = 1)
		  public void LoginSweden() throws InterruptedException, UnknownHostException
		  {
			    SUL = PageFactory.initElements(driver, SwedenLIVELogin.class);
				Thread.sleep(3000);
				SUL.UsernameSweden.sendKeys("ehr");
				SUL.PasswordSweden.sendKeys("Perkin@123ehr");
		      
				SUL.SignInSweden.click();
				Thread.sleep(3000);
				
				driver.close();

		  }
}

