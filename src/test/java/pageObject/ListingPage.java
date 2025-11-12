package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ListingPage extends BasePage
{
	public ListingPage(WebDriver d)
	{
		super(d);
	}
	

	@FindBy(xpath="//span[normalize-space()='Ground Report']")
	public WebElement Banner_Ground_Report;
	
	@FindBy(xpath="(//div[@class='B1S3_content__thumbnail__wrap__iPgcS content__thumbnail__wrap '])[1]")
	public WebElement Big_Thumbnail;
	
	public void clickBigThumbnail()
	{
		Big_Thumbnail.click();
	}

}
