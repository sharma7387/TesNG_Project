package com.irctc.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	private WebDriver driver;
	
	// Initialize all elements using @FindBy
	
	@FindBy(xpath="//*[@id='origin']/span/input")
	private WebElement fromstationfield;
	
	@FindBy(xpath="//*[@id='destination']/span/input")
	private WebElement tostationfield;
	
	@FindBy(xpath="//*[@id='jDate']/span/input")
	private WebElement journetDateInput;
	
	@FindBy(xpath="//Button[text()='Search']")
	public WebElement submitButton;
	
	public HomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enterFromStation(String from)
	{
		fromstationfield.clear();
		fromstationfield.sendKeys(from);
	}
	
	public void enterToStation(String to)
	{
		tostationfield.clear();
		tostationfield.sendKeys(to);
	}
	
	public void selectJourneyDate(String date)
	{
		journetDateInput.clear();
		journetDateInput.sendKeys(date);
	}
	
	public void clickOnSearchButton()
	{
		submitButton.click();
	}
	
	public void searchTrain(String from, String to, String date)
	{
		enterFromStation(from);
		enterToStation(to);
		selectJourneyDate(date);
		clickOnSearchButton();
	}
}
