package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataFromMultipleRow {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
	FileInputStream fis=new FileInputStream("./src\\test\\resources\\Book1.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("Sheet2");
	int rowcount=sh.getLastRowNum();
	for(int row=1;row<=rowcount;row++)
	{
		String name=sh.getRow(row).getCell(1).getStringCellValue();
		System.out.println(name);
	}
	
	

	}

}
