package com.irctc.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilis {

	public static Object[][] getExcelData(String filepath,String sheetName)
	{
		Object[][] data = null;
		
		try
		{
			FileInputStream fis = new FileInputStream(filepath);
			Workbook workbook = new XSSFWorkbook(fis);
			Sheet sheet = workbook.getSheet(sheetName);
			int rowCount = sheet.getPhysicalNumberOfRows();
			int colCount = sheet.getRow(0).getLastCellNum();
			
			data = new Object[rowCount-1][colCount];
			
			for(int i = 1;i < rowCount;i++)
			{
				Row row = sheet.getRow(i);
				for(int j = 0;j < colCount;j++)
				{
					Cell cell = row.getCell(j);
					data[i-1][j] = cell == null ? "" : getCellValue(cell);
				}
			}			
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		return data;
	}
	
	private static String getCellValue(Cell cell)
	{
		switch(cell.getCellType())
		{
		case STRING: return cell.getStringCellValue();
		case NUMERIC: return String.valueOf((long) cell.getNumericCellValue());
		case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
		default: return "";
		
		}
	}
}
