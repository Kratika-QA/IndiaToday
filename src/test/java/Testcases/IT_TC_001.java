package Testcases;


import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObject.HomePage;

public class IT_TC_001 extends BaseClass
{
	
	@Test
	public void Verify_Logo()
	{
		
		HomePage hp=new HomePage(d);
		boolean lg=hp.ITLogo.isDisplayed();
		Assert.assertTrue(lg);
		
		boolean ltv=hp.LiveTV_Top_Icon.isDisplayed();
		Assert.assertTrue(ltv);
		
		boolean srch=hp.Search_Top_Icon.isDisplayed();
		Assert.assertTrue(srch);
		
		boolean mag=hp.Magazine_Top_Icon.isDisplayed();
		Assert.assertTrue(mag);
        
		
	}

}
