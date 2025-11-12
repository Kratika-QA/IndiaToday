package Testcases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObject.HamburgerPage;
import pageObject.ListingPage;

public class IT_TC_002_HM_Navigation extends BaseClass 
{
	@Test
	public void HM_Navigation() throws InterruptedException
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		HamburgerPage hmp=new HamburgerPage(d);
		hmp.clickHmHome();
		
		hmp.clickHmGroundReport();
		ListingPage lp=new ListingPage(d);
		boolean GR=lp.Banner_Ground_Report.isDisplayed();
		Assert.assertTrue(GR);
		lp.clickBigThumbnail();
		Thread.sleep(3000);
		
		hmp.clicHmkLifestyle();
		//boolean GR=lp.Banner_Ground_Report.isDisplayed();
		//Assert.assertTrue(GR);
		lp.clickBigThumbnail();
		System.out.println("Clicked");
		Thread.sleep(3000);
		
		hmp.clickHmIndia();
		hmp.clickHmSouth();
		hmp.clickHmBusiness();
		hmp.clickHmTechnology();
		hmp.clickHmVideos();
	}
}
