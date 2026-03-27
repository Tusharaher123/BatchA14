package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPom {
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement add;
	@FindBy(xpath = "//input[@name='firstName']")
	private WebElement firstname;
	@FindBy(xpath = "//input[@name='middleName']")
	private WebElement middleName;
	@FindBy(xpath = "//input[@name='lastName']")
	private WebElement lastName;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement save;
	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[6]")
	private WebElement otherId;
	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[7]")
	private WebElement licenseNumber;
	@FindBy(xpath = "(//i[contains(@class,'oxd-date-input-icon')])[1]")
	private WebElement licenseDate;
	@FindBy(xpath = "(//input[@placeholder=\"yyyy-dd-mm\"])[1]")
	private WebElement nationlity;
	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[2]")
	private WebElement maritalStatus;
	@FindBy(xpath = "(//input[@placeholder=\"yyyy-dd-mm\"])[2]")
	private WebElement birthDate;
	@FindBy(xpath = "(//span[contains(@class,'oxd-radio-input')])[1]")
	private WebElement gender;
	@FindBy(xpath = "//p[contains(@class,'orangehrm-form-hint')]")
	private WebElement qualification;
	public PimPom(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getAdd() {
		return this.add;
	}
	public WebElement getFirstName() {
		return firstname;
	}
	public WebElement getMiddleName() {
		return middleName;
	}
	public WebElement getLastName() {
		return lastName;
	}
	public WebElement getSave() {
		return save;
	}
	public WebElement getOtherId() {
		return otherId;
	}
	public WebElement getLicenseNumber() {
		return licenseNumber;
	}
	public WebElement getLicenseDate() {
		return licenseDate;
	}
	public WebElement getNationality() {
		return nationlity;
	}
	public WebElement getMaritalStatus() {
		return maritalStatus;
	}
	public WebElement getBirthDate() {
		return birthDate;
	}
	public  WebElement getGender() {
		return gender;
	}
	public WebElement getQualification() {
		return qualification;
	}

}
