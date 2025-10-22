package com.irctc;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.irctc.pages.HomePage;
import com.irctc.utils.ExcelUtilis;

public class HomePageTest extends BaseTest {
	
	String excelPath = System.getProperty("user.dir") + "/testdata/TrainData.xlsx";
	
	@DataProvider(name = "trainData")
	public Object[][] getTrainData()
	{
		return ExcelUtilis.getExcelData(excelPath, "SearchData");
	}
	
	@Test(dataProvider = "trainData", timeOut = 6000)
	public void verifySearchTrain(String from, String to, String date) throws InterruptedException
	{
		HomePage home = new HomePage(driver);
		home.searchTrain(from, to, date);
		
	}

}
