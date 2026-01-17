package excelData;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_Data {
public static void main(String[] args) throws IOException {
	FileInputStream fis=new FileInputStream("C:\\Users\\Rohit_Chauhan\\Downloads\\exceldata.xlsx");
		
	XSSFWorkbook workbook=new XSSFWorkbook(fis);
	int sheets=workbook.getNumberOfSheets();
	for(int i=0;i<sheets;i++) {
		if(workbook.getSheetName(i).equalsIgnoreCase("userdata"))
		{
			
	XSSFSheet sheet=	workbook.getSheetAt(i);
	Iterator<Row> rows=sheet.iterator();
	Row firstrow=rows.next();
	Iterator<Cell>ce=firstrow.cellIterator();
	int column=0;
	int k=0;
	while(ce.hasNext()) {
		Cell value=ce.next();
		if(value.getStringCellValue().equalsIgnoreCase("UserName")) {
			column=k;
		}
		k++;
	}
	System.out.println(column);
	}}
}
}
