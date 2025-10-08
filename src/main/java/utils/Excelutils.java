package utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutils {
	
	public static Object[][] getExcelData(String sheetName) 
	{
		List<Object[]> data=new ArrayList<>();
		try
		{
			FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"/src/main/resource/Credentials.xlsx");
			Workbook workbook=new XSSFWorkbook(file);
			Sheet sheet=workbook.getSheet(sheetName);
			DataFormatter dataFormat=new DataFormatter(); 
			Iterator<Row> rows=sheet.iterator();
			rows.next();
			
			if(!rows.hasNext())
			{
				workbook.close();
				return new Object[0][0];
			}
			
			while(rows.hasNext())
			{
				Row row=rows.next();
				int cols=row.getPhysicalNumberOfCells();
				Object[] rowData=new Object[cols];
				for(int i=0;i<cols;i++)
				{
					Cell cell=row.getCell(i);
					String value=(cell==null)?" ":dataFormat.formatCellValue(cell);
					rowData[i]=value;
				}
				data.add(rowData);
				
	     	}
			workbook.close();
		}
		catch(Exception e)
		{
			System.out.println("Error in File");
			e.printStackTrace();
		}
		
		return data.toArray(new Object[0][]);
	}

}
