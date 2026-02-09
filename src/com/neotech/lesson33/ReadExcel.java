package com.neotech.lesson33;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

	public static void main(String[] args) throws IOException {

		String filePath = System.getProperty("user.dir") + "/test_data/Test.xlsx";

		//to properly read the excel file, we will create FileInputStream
		FileInputStream fis = new FileInputStream(filePath);
		
		Workbook book = new XSSFWorkbook(fis);
		
		Sheet sheet = book.getSheetAt(0); //first sheet from the left
		
		//how can i get the number of rows?
		
		int rows = sheet.getPhysicalNumberOfRows();
		System.out.println(rows);
		
		//lets get the number of colmns in first row
		int cols = sheet.getRow(0).getLastCellNum();
		System.out.println(cols);
		
		//can i print every cell value in my sheet?
		for(int row =0; row<rows; row++) {
			for(int col=0; col<cols; col++) {
				System.out.print(sheet.getRow(row).getCell(col).toString() + " | ");
				
			}
			System.out.println();
		}
		
		book.close();
		fis.close();
		
	}

}
