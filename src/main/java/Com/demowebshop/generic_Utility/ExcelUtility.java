package Com.demowebshop.generic_Utility;

import java.io.FileInputStream;
import java.io.IOException;import java.lang.reflect.Array;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

		public String filePath = "./src/test/resources/DWS_CommonData/CommonData.properties";
		public String fetchDataFromSingleCellInExcelFile(String sheetname, int rowNum, int cellNum) throws EncryptedDocumentException, IOException
		{
			FileInputStream fis= new FileInputStream(filePath);
			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet(sheetname);
			String value=sh.getRow(rowNum).getCell(cellNum).getStringCellValue();
			wb.close();
			fis.close();
			return value;
			
		}	
		public Object[][] getExcelDataByDataProvider(String sheetname) throws EncryptedDocumentException, IOException
		{
			FileInputStream fis=new FileInputStream("filepath");
			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet(sheetname);
			int rows = sh.getLastRowNum();
			//sh.getPhysicalNumberOfRows();//abstract method in sheet
			int col = sh.getRow(0).getLastCellNum();
			
			Object[][] data=new Object[rows][col];
			for(int i=0;i<rows;i++)
			{
			Row row = sh.getRow(i);
				for(int j=0;j<col;j++)
				{
					Cell cell=row.getCell(j);
					data[i-1][j]=cell.toString();
				}
			}
			wb.close();
			fis.close();
			return data;
			}
}

	


