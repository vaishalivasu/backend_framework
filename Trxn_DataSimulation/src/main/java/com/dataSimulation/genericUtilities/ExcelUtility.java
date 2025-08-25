package com.dataSimulation.genericUtilities;
import java.io.FileInputStream;

import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public static String path;
	
	/**
	 * read data from excel sheet based on row and column index
	 * @param sheetName
	 * @param rowNum
	 * @param cell
	 * @return
	 * @throws Throwable
	 */
	public String getDataFromExcel(String sheetName,int rowNum,int cell) throws Throwable {
		
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(cell).getStringCellValue();
		wb.close();
		return data;
	}
	
	/**
	 * get the used row count based on sheet name
	 * @param sheetName
	 * @return
	 * @throws Throwable
	 */
	public int getRowCount(String sheetName) throws Throwable {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;
	}
	
	/**
	 * write data back to excel based on cell index
	 * @param sheetName
	 * @param rowNum
	 * @param cell
	 * @throws Throwable
	 */
	public void setDataIntoExcel(String sheetName,int rowNum,int cell,String value) throws Throwable {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(rowNum).getCell(cell).setCellValue(value);
		FileOutputStream fos = new FileOutputStream(path);
		wb.write(fos);
		wb.close();
	}
	
	/**
	 * This method is used to fetch the data from excel sheet based on the condition
	 * @param excelPath
	 * @param sheetName
	 * @param testcaseName
	 * @param requiredKey
	 * @return
	 * @throws Throwable
	 */
	public String getDataFromExcelBasedOnCondition(String excelPath, String sheetName, String testcaseName, String requiredKey) throws Throwable {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetName);
		String value = "";
		String actualTestCaseName = "";
		String actualKey = "";
		boolean flag = false;
		for(int i = 0; i <= sheet.getLastRowNum(); i++) {
			try {
				actualTestCaseName = sheet.getRow(i).getCell(0).getStringCellValue();
			}
			catch(Exception e){
			}
			if(actualTestCaseName.equalsIgnoreCase(testcaseName)) {
				for (int j = 1; j < sheet.getRow(i).getLastCellNum(); j++) {
					try {
						actualKey = sheet.getRow(i-1).getCell(j).getStringCellValue();
					}
					catch(Exception e) {
					}
					if(actualKey.equalsIgnoreCase(requiredKey)) {
						try {
							value = sheet.getRow(i).getCell(j).toString();
						}catch(Exception e) {
						}
						flag = true;
						break;
					}
				}
			}
			if(flag) {
				break;
			}
		}
		wb.close();
		return value;
	}
}

