package com.OrangeHrm.util;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BasePage {
	
public static WebDriver driver; //declaration
	
	public static WebDriver launchBrowser(String browsername) {
		if(browsername.equals("chrome")) {
			driver = new ChromeDriver(); //initialization
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		else if(browsername.equals("edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new FirefoxDriver();
		}
		return driver;
		
	}
	public static void openUrl(String url) {
		driver.get(url);
	}
	
	public static void closeBrowser() {
		driver.close();
	}
	public void enterText(By by, String EMail) {
		driver.findElement(by).sendKeys(EMail);
	}
	public void clickButton(By by) {
		driver.findElement(by).click();
	}
	public static void getContext(By by) {
		driver.findElement(by).getText();
	}
 }