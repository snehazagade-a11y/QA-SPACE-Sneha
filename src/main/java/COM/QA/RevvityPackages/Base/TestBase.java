package COM.QA.RevvityPackages.Base;

import java.io.FileInputStream;
import java.net.UnknownHostException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase 
{
    public static WebDriver driver;
    public static Properties prop;
    public static WebDriverWait wait;

    static 
    {
        try 
        {
            FileInputStream fin = new FileInputStream
            		("/home/plus91/Desktop/SnehaWorkspace/RevvityWeeklyLoginCheckup/src/main/java/COM/QA/RevvityIndia/Config/ConfigRI.properties");
            prop = new Properties();
            prop.load(fin);
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }

    public static void initialize() throws UnknownHostException  
    {
        WebDriverManager.chromedriver().setup();
        ChromeOptions chromeOptions = new ChromeOptions();
       // chromeOptions.addArguments("--start-maximized");
       // chromeOptions.addArguments("--remote-allow-origins=*");
        //chromeOptions.addArguments("--disable-extensions");

        driver = new ChromeDriver(chromeOptions);

        
        
       /* String RevvityUATURL = prop.getProperty("RevvityUATURL");
        String RevvitySweden = prop.getProperty("RevvitySweden");
        driver.get(RevvityUATURL);
        driver.get(RevvitySweden);

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));*/
    }
}