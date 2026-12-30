package com.utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	public String toReadDataFromExcel(String sheetname,int rowno,int cellno) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/asgtestdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		DataFormatter format = new DataFormatter();

	    String data = format.formatCellValue(
	            wb.getSheet(sheetname).getRow(rowno).getCell(cellno));
		return data;
	}
	public String readNumericdataFromExcel(String sheetname,int rowno,int cellno) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/asgtestdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		 String data = wb.getSheet(sheetname).getRow(rowno).getCell(cellno).getStringCellValue();
		 wb.close();
		 return data;
	}
public int toGetLastRowNum(String sheetname ) throws EncryptedDocumentException, IOException
{
	FileInputStream fis=new FileInputStream("./src/test/resources/asgtestdata.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	int data = wb.getSheet(sheetname).getLastRowNum();
	wb.close();
	return data;
	
}
public void toWriteDataBackToExcel(String sheetname,int rowno,int cellno,String data) throws EncryptedDocumentException, IOException
{
	FileInputStream fis=new FileInputStream("../src/test/resources/asgtestdata.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	wb.getSheet(sheetname).getRow(rowno).createCell(cellno).setCellValue(data);
	FileOutputStream fos=new FileOutputStream("./src/test/resources/asgtestdata.xlsx");
	wb.write(fos);
	wb.close();

	
}
}
