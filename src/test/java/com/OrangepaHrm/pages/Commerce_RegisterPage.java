package com.OrangepaHrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.OrangeHrm.util.BasePage;

public class Commerce_RegisterPage extends BasePage {
	WebDriver driver;
	public Commerce_RegisterPage(WebDriver driver) {
		this.driver = driver;
	}
	By Register = By.xpath("//a[@class='ico-register']");
	By Female = By.xpath("//label[@for='gender-female']");
	By FirstNameL = By.xpath("//input[@id='FirstName']");
	By LastNameL = By.xpath("//input[@id='LastName']");
	By EMail = By.xpath("//input[@id='Email']");
	By Password = By.xpath("//input[@id='Password']");
	By ConfirmPassword = By.xpath("//input[@id='ConfirmPassword']");
	By RegisterButtonL = By.xpath("//button[@id='register-button']");
	
	public void clickRegisterElement() {
		super.clickButton(Register);
		}
	public void clickFemaleElement() {
		super.clickButton(Female);
		}
	public void enterFirstName(String FirstName) {
		super.enterText(FirstNameL, FirstName);
	}
	public void enterLastName(String LastName) {
		super.enterText(LastNameL, LastName);
	}
	public void enterEMail(String EMailName) {
		super.enterText(EMail, EMailName);
	}
	public void enterPassword(String Pass) {
		super.enterText(Password, Pass);
	}
	public void enterConfirmPassword(String Pass) {
		super.enterText(ConfirmPassword, Pass);
	}
	public void enterRegisterButtonL(String RegisterButton) {
		super.enterText(RegisterButtonL, RegisterButton);
	}


}
