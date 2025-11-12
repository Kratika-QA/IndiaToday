package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HamburgerPage extends BasePage
{
	public HamburgerPage(WebDriver d)
	{
		super(d);
	}
	
	// Hamburger elements

	@FindBy(xpath="//a[normalize-space()='Home']")
	public WebElement HM_Home;
	@FindBy(xpath="//a[contains(text(),'Ground Report')]")
	public WebElement HM_Ground_Report;
	@FindBy(xpath="//a[contains(text(),'Life+Style')]")
	public WebElement HM_Lifestyle;
	@FindBy(xpath="//a[@class='jsx-24eb2c73dea34577'][normalize-space()='India']")
	public WebElement HM_India;
	@FindBy(xpath="//a[@class='jsx-24eb2c73dea34577'][normalize-space()='South']")
	public WebElement HM_South;
	@FindBy(xpath="//div[@title='Global']")
	public WebElement HM_Global;
	@FindBy(xpath="//a[@title='Business']")
	public WebElement HM_Business;
	@FindBy(xpath="//a[normalize-space()='Technology']")
	public WebElement HM_Technology;
	@FindBy(xpath="//div[@title='Showbuzz']")
	public WebElement HM_Showbuzz;
	@FindBy(xpath="//a[@class='jsx-24eb2c73dea34577'][normalize-space()='Videos']")
	public WebElement HM_Videos;
	
	public void clickHmHome()
	{
		HM_Home.click();
	}
	
	public void clickHmGroundReport()
	{
		HM_Ground_Report.click();
	}
	
	public void clicHmkLifestyle()
	{
		HM_Lifestyle.click();
	}
	
	public void clickHmIndia()
	{
		HM_India.click();
	}
	
	public void clickHmSouth()
	{
		HM_South.click();
	}
	
	public void clickHmGlobal()
	{
		HM_Global.click();
	}
	
	public void clickHmBusiness()
	{
		HM_Business.click();
	}
	public void clickHmTechnology()
	{
		HM_Technology.click();
	}
	public void clickHmShowbuzz()
	{
		HM_Showbuzz.click();
	}
	
	public void clickHmVideos()
	{
		HM_Videos.click();
	}
	
}
