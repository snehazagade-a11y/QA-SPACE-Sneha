package RevvityUATLoginCheckTestCases;

import java.net.UnknownHostException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


import COM.QA.RevvityPackages.Base.TestBase;
import COM.QA.RevvityUATPackages.Login.InidaUATLogin;

public class RevvityIndiaUATLoginTestCase extends TestBase
{
  public static WebDriverWait wait;
  private InidaUATLogin IUL;
  
  @Test(priority = 0)
  public void InitializeCall() throws UnknownHostException, InterruptedException
  {
	  initialize();
	  Thread.sleep(1000);
	  String RevvityIndiaUATURL = prop.getProperty("RevvityIndiaUATURL");
	  driver.get(RevvityIndiaUATURL);
	  driver.manage().window().maximize();
      wait = new WebDriverWait(driver, Duration.ofSeconds(15));
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
  }
    
  @Test(priority = 1)
  public void LoginChennai() throws InterruptedException, UnknownHostException
  {
	    IUL = PageFactory.initElements(driver, InidaUATLogin.class);
		Thread.sleep(3000);
		IUL.UsernameChennai.sendKeys("admin");
		IUL.PasswordChennai.sendKeys("Perkin@123admin");
      
		IUL.SignInChennai.click();
		
		Thread.sleep(3000);
		
		driver.close();
   }
}
