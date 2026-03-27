package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePagePom {
@FindBy(xpath = "//span[text()='Admin']")
private WebElement admin;
@FindBy(className = "oxd-userdropdown-tab")
private WebElement profile_icon;
@FindBy(xpath = "//a[text()='Logout']")
private WebElement logout; 
@FindBy(xpath = "(//a[@class='oxd-main-menu-item'])[2]")
private WebElement pimButton;



public HomePagePom(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
public WebElement admin() {
	return admin;
} 
public WebElement profileIcon() {
	return profile_icon;
} 
public WebElement logout() {
	return logout;

}
public WebElement getPim() {
	return this.pimButton;
}
}
