package day40_excelReadWrite;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReadOperation 
{

	public static void main(String[] args) throws IOException
	{
		// Excel File--->Workbook--->Sheets--->Rows----Cells
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\Testdata\\data.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int NoOfRow = sheet.getLastRowNum();
		int NoOfCol = sheet.getRow(0).getLastCellNum();
		
		//System.out.println("Total number of row::  " + NoOfRow); //5
		//System.out.println("No of column:: " + NoOfCol); //4
		
		for(int r=0;r<=NoOfRow;r++)
		{
			XSSFRow currentRow = sheet.getRow(r);
			for(int c=0;c<NoOfCol;c++)
			{
				XSSFCell cell = currentRow.getCell(c);
				System.out.print(cell.toString() + "\t");
			}
			System.out.println();
		}
		
		file.close();

	}

}
