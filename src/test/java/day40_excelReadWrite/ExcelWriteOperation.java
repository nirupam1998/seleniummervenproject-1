package day40_excelReadWrite;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriteOperation 
{
	// Excel File--->Workbook--->Sheets--->Rows----Cells
	public static void main(String[] args) throws IOException 
	{
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\Testdata\\datadynamic.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter How many row?: ");
		int row = sc.nextInt();
		
		System.out.println("Enter how many Column:: ");
		int col = sc.nextInt();
		
		for(int i=0;i<row;i++)
		{
			XSSFRow currentRow = sheet.createRow(i);
			
			for(int j=0;j<col;j++)
			{
				currentRow.createCell(j).setCellValue(sc.next());
			}
		}
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File Created.....!!!");
	}

}
