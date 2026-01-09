package com.OrangeHrm.TestCase;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import com.OrangeHrm.util.BasePage;
import com.OrangeHrm.util.PropertyFile;
import com.OrangepaHrm.pages.LoginPage;

public class LoginTest {
	WebDriver driver;
	@BeforeSuite	
	public void setup() throws Exception {
	String browsername=	PropertyFile.getData("config", "Chrome");
	System.out.println(browsername);
	driver = BasePage.launchBrowser(browsername);
	String url=PropertyFile.getData("config", "url");
	BasePage.openUrl(url);
	}
	@AfterSuite
	public void tearDown() {
		BasePage.closeBrowser();
	}
	
	@Test
	public void validLogin() throws Exception {
		LoginPage page=new LoginPage(driver);
		page.enterEMail(PropertyFile.getData("config", "username"));
		page.enterPassword(PropertyFile.getData("config", "password"));
		page.clickElement();
	}
}