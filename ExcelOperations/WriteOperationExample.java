package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteOperationExample {

	public static void main(String[] args) throws IOException {
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\src\\com\\ExcelOperations\\ExcelData.xlsx");
	
	XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
	XSSFSheet workbookSheet=excelWorkbook.createSheet("Testing");
	XSSFRow sheetOfRow=workbookSheet.createRow(1);
	XSSFCell RowOfCell=sheetOfRow.createCell(9);
	RowOfCell.setCellValue("Selenium");
	
	FileOutputStream saveExcelTestDataFile=new FileOutputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10-30 Batch\\CoreJava\\src\\com\\ExcelOperations\\ExcelData.xlsx"); 
	excelWorkbook.write(saveExcelTestDataFile);
	}

}
