package com.pandemic.cucumber.utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	
	public static HashMap<String, String> storeValues = new HashMap<>();

	public static List<HashMap<String, String>> data(String filepath, String sheetName) {
		
		List<HashMap<String, String>> mydata = new ArrayList<>();
		
		try {
			System.out.println("Reading Excel file: " + filepath);
			System.out.println("Sheet name: " + sheetName);
			
			FileInputStream fs = new FileInputStream(filepath);
			XSSFWorkbook workbook = new XSSFWorkbook(fs);
			XSSFSheet sheet = workbook.getSheet(sheetName);
			
			if (sheet == null) {
				System.err.println("Sheet '" + sheetName + "' not found in Excel file!");
				return mydata;
			}
			
			Row HeaderRow = sheet.getRow(0);
			if (HeaderRow == null) {
				System.err.println("Header row (row 0) is empty or missing!");
				return mydata;
			}
			
			int totalRows = sheet.getPhysicalNumberOfRows();
			System.out.println("Total rows in Excel sheet: " + totalRows);
			
			for (int i = 1; i < totalRows; i++) 
				{
				Row currentRow = sheet.getRow(i);
				if (currentRow == null) {
					System.out.println("Row " + i + " is empty, skipping...");
					continue;
				}
				
				HashMap<String, String> currentHash = new HashMap<String, String>();
				int cellCount = currentRow.getPhysicalNumberOfCells();
				System.out.println("Row " + i + " has " + cellCount + " cells");
				
				for (int j = 0; j < cellCount; j++) 
					{
					Cell currentCell = currentRow.getCell(j);
					Cell headerCell = HeaderRow.getCell(j);
					
					if (headerCell == null) {
						System.err.println("Header cell at column " + j + " is null!");
						continue;
					}
					
					String headerName = headerCell.getStringCellValue();
					
					if (currentCell == null) {
						currentHash.put(headerName, "");
						System.out.println("Cell at row " + i + ", column " + j + " (" + headerName + ") is empty");
						continue;
					}
					
					switch (currentCell.getCellType()) 
						{
							case STRING:
								String stringValue = currentCell.getStringCellValue();
								currentHash.put(headerName, stringValue);
								System.out.println("Row " + i + ", " + headerName + ": " + stringValue);
							break;
							case NUMERIC:
						        String numericValue = String.valueOf((long) currentCell.getNumericCellValue());
						        currentHash.put(headerName, numericValue);
						        System.out.println("Row " + i + ", " + headerName + ": " + numericValue);
						    break;
							default:
								currentHash.put(headerName, "");
								System.out.println("Row " + i + ", " + headerName + ": (unsupported cell type)");
							break;
						}
					}
				mydata.add(currentHash);
				}
			fs.close();
			System.out.println("Successfully read " + mydata.size() + " data rows from Excel");
			} catch (Exception e) {
			System.err.println("Error reading Excel file: " + e.getMessage());
			e.printStackTrace();
		}
		return mydata;
	}
}
