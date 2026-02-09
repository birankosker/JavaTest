package com.neotech.lesson33;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelIntro {

	public static void main(String[] args) throws IOException {

		//locate the excel file
		String filePath = System.getProperty("user.dir") + "/test_data/Test.xlsx";
		
		Workbook book = new XSSFWorkbook(filePath);
		
		Sheet testData = book.getSheet("TestData");
		
		Row firstRow = testData.getRow(0);
		
		Cell firstCell = firstRow.getCell(0);
		
		String firstCellInfo = firstCell.toString();
		System.out.println(firstCellInfo);
		
		//how can i get NY: row2, column 3
		Row rowNY = testData.getRow(2);
		Cell cellNY = rowNY.getCell(3);
		System.out.println(cellNY.toString());
		
		String cellGarfield = testData.getRow(1).getCell(2).toString();
		System.out.println(cellGarfield);
		
		
	}

}
