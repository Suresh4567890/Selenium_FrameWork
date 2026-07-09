package org.common;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class XLUtility {
	
	    public static FileInputStream fi;
	    public static XSSFWorkbook workbook;
	    public static XSSFSheet sheet;
	    public static XSSFRow row;
	    public static XSSFCell cell;
	    
	    // Method to get the row count in a specified sheet of an Excel file
	    public static int getRowCount(String xlfile, String xlsheet) throws IOException {
	        fi = new FileInputStream(xlfile);
	        workbook = new XSSFWorkbook(fi);
	        sheet = workbook.getSheet(xlsheet);
	        int rowcount = sheet.getLastRowNum();
	        fi.close();
	        return rowcount;
	    }

	    public static int getCellCount(String xlfile, String xlsheet, int rownum) throws IOException {
	        fi = new FileInputStream(xlfile);
	        workbook = new XSSFWorkbook(fi);
	        sheet = workbook.getSheet(xlsheet);
	        row = sheet.getRow(rownum);
	        int cellcount = row.getLastCellNum();
	        fi.close();
	        return cellcount;
	    }

	    public static String getCellData(String xlfile, String xlsheet, int rownum, int colnum) throws IOException {
	        fi = new FileInputStream(xlfile);
	        workbook = new XSSFWorkbook(fi);
	        sheet = workbook.getSheet(xlsheet);
	        row = sheet.getRow(rownum);
	        cell = row.getCell(colnum);
	        DataFormatter formatter = new DataFormatter();
	        String data;
	        try {
	            data = formatter.formatCellValue(cell); // return the formatted value of a cell as a string
	        } catch (Exception e) {
	            data = "";
	        }
	        fi.close();
	        return data;
	    }

	    public static void closeWorkbook() throws IOException {
	        workbook.close();
	    }
	    
	    
	/*    @DataProvider(name = "exceldata")
	    public static Object[][] getData() throws IOException {
	        String path = System.getProperty("user.dir") + "/ExcelData/testdata.xlsx";
	        int rowCount = getRowCount(path, "sheet1");
	        int colCount = getCellCount(path, "sheet1", 0); // Assuming all rows have the same number of columns

	        Object[][] testData = new Object[rowCount][colCount];
	        
	        for (int i = 0; i < rowCount; i++) {
	            for (int j = 0; j < colCount; j++) {
	                testData[i][j] = getCellData(path, "sheet1", i + 1, j); // Adjusted row index to start from 1
	            }
	        }
	        return testData;
	    }    
	    
	    
	/*	 @DataProvider(name = "exceldata")
		    public static Object[][] getData() throws IOException {
		        String path = System.getProperty("user.dir") + "/ExcelData/testdata.xlsx";
		        int rownum = getRowCount(path, "sheet1");
		        int colcount = getCellCount(path, "sheet1", 1);
		        Object[][] logindata = new Object[rownum][colcount];
		        
		        for (int i = 1; i < rownum; i++) {
		            for (int j = 0; j < colcount; j++) {
		                logindata[i-1][j] = getCellData(path,"sheet1", i, j);
		            }
		        }
		        
		        closeWorkbook();
		        return logindata;
		    }   */

	


}
