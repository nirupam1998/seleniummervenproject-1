package day_41_excelUtil;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FDCalculator 
{

	public static void main(String args[]) throws IOException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String filepath = System.getProperty("user.dir") + "\\Testdata\\caldata.xlsx";
		
		int totalRow = ExcelUtils.getRowCount(filepath, "Sheet1");
		
		System.out.println(totalRow);
		
		
	}
}
