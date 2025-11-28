package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDatas {
	
	public static Object[][] fetchExceldata(String sheetname) {
		XSSFWorkbook Workbook=null;
		try {
			FileInputStream fis = new FileInputStream("C:\\Users\\Ilang\\eclipse-workspace\\practutorialninja\\exceldata\\testdata.xlsx");
			Workbook = new XSSFWorkbook(fis);			
		} catch (Exception e) {
			e.printStackTrace();
		}
		XSSFSheet sheet = Workbook.getSheet(sheetname);
		int lastRowNum = sheet.getLastRowNum();
		int lastCellNum = sheet.getRow(0).getLastCellNum();
		
		Object[][] data= new Object[lastRowNum][lastCellNum];
		
		for(int i=0;i<lastRowNum;i++) {
			XSSFRow row = sheet.getRow(i+1);
			for(int j=0;j<lastCellNum;j++) {
				XSSFCell cell = row.getCell(j);
				CellType cellType = cell.getCellType();
				
				switch(cellType) {
				case STRING:
					data[i][j] = cell.getStringCellValue();
					break;
				case NUMERIC:
					data[i][j]=Integer.toString((int) cell.getNumericCellValue());
					break;
				}
			}
		}
		return data;
	}

}
