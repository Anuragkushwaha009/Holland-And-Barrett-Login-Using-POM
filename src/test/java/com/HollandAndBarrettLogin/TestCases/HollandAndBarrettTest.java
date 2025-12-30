package com.HollandAndBarrettLogin.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.HollandAndBarrettLogin.Page.LoginHBTest;
import com.Utilites.Helper;

import library.Reusability;

public class HollandAndBarrettTest {
	public WebDriver driver;
	
	@Test
	public void CheckValidUser() {
		WebDriver driver=Helper.startBrowser("chrome", 
				"https://auth.hollandandbarrett.com/u/login?");
		
		Reusability.capturesscreenshot(driver, "Step1. Open hollandandbarrett login page");
		LoginHBTest loginpage =PageFactory.initElements(driver,LoginHBTest.class );
		loginpage.login_HB("student", "Password123");
		driver.quit();
		Reusability.capturesscreenshot(driver, "Step2. Login To hollandandbarrett Application");
	}

}
