package com.HollandAndBarrettLogin.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginHBTest {
	WebDriver driver;
	//Constructor
	public LoginHBTest(WebDriver driver) {
		this.driver=driver;	
	}
	@FindBy(id ="username")
	WebElement email;
	
	@FindBy(name ="password")
	WebElement password;
	
	@FindBy(name ="action")
	WebElement loginbtn;
	
	//Method
	public void login_HB(String uname,String pass) {
		email.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}
}
