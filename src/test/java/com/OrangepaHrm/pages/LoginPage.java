package com.OrangepaHrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.OrangeHrm.util.BasePage;

public class LoginPage extends BasePage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By EMail = By.xpath("//input[@placeholder='Username']");
	By Password = By.xpath("//input[@placeholder='Password']");
	By login = By.xpath("//button[text()=' Login ']");
	By Dashboard = By.xpath("//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']");
	
	public void enterEMail(String EMailname) {
		super.enterText(EMail, EMailname);
		}
	public void enterPassword(String pass) {
		super.enterText(Password, pass);
		}
	public void clickElement() {
		super.clickButton(login);
		}
}