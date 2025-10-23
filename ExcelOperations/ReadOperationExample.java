package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadOperationExample {

	public static void main(String[] args) throws IOException {
		
		//1. Identify the excel in your system.
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\src\\com\\ExcelOperations\\ExcelData.xlsx");
		
		//2. Identify the workbook in the excel
		XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
	
		//3. Identify the sheets in the workbook.
		XSSFSheet workbookSheet=excelWorkbook.getSheet("Sheet1");
	
		//4. Identify the rows in the sheet.
		XSSFRow sheetOfRow=workbookSheet.getRow(6);
		
		//5. Identify the columns in the row.
		XSSFCell rowOfCell=sheetOfRow.getCell(3);
		
		//6. read/write the data in the cells.
		String testData=rowOfCell.getStringCellValue();
		System.out.println(testData);
	
	}

}
