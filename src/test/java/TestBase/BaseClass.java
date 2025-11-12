package TestBase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;


public class BaseClass 
{
    public WebDriver d;
	@BeforeClass
	public void launchPage()
	{
		d=new ChromeDriver();
		d.manage().deleteAllCookies();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		d.manage().window().maximize();
		d.get("https://www.indiatoday.in/");	
	}
	
	@AfterClass
	public void closePage()
	{
		d.quit();
	}
}
