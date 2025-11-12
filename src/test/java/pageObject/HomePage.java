package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
	public HomePage(WebDriver d)
	{
		super(d);
	}
	
	//Hamburger menu Contents
	@FindBy(xpath="//div[@class='jsx-75e850f48341c640 it__logo']//a[@title='India Today']//*[name()='svg']//*[name()='path'][2]") 
	public WebElement ITLogo;
	@FindBy(xpath="//div[@class='jsx-75e850f48341c640 navitem']") 
	public WebElement Magazine_Top_Icon;
	@FindBy(xpath="//div[@id='search']//*[name()='svg']")
	public WebElement Search_Top_Icon; 
	@FindBy(xpath="//div[@id='livetv']//a//*[name()='svg']//*[name()='g' and contains(@class,'jsx-75e850')]//*[name()='path' and contains(@class,'jsx-75e850')]")
	public WebElement LiveTV_Top_Icon;
	
	

}