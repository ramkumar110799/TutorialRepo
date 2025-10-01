package utils;

import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFDataValidationHelper;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class GetData {
	
	static XSSFWorkbook workbook; 
	
	@DataProvider(name= "getData")
	public static Object[][] getExcelData() throws IOException{
		
		String filepath = "./data/TestDatapom.xlsx";
		
		workbook = new XSSFWorkbook(filepath);
		XSSFSheet sheet = workbook.getSheetAt(0);
		int rowcount = sheet.getPhysicalNumberOfRows();
		int columncount = sheet.getRow(0).getLastCellNum();
		
		Object[][] data = new Object[rowcount-1][columncount];
		
		for(int i=1 ; i< rowcount; i++) {
			
			XSSFRow row = sheet.getRow(i);
			for (int j = 0 ; j< columncount; j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter dft = new DataFormatter();
				String value = dft.formatCellValue(cell);
				data[i-1][j] = value	;		
				}
			
		}
		
		workbook.close();
		return data;
		
		
	}
	
	
	
}
