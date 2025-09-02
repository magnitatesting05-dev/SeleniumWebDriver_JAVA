package com.qa.testng;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test23 {
	@DataProvider(name="testdata")
	
	public Object[][] testDataMethod() throws Exception
	{
		//1.  Take the Read permission of the file and get the file from HardDisk to RAM .
		File f=new File("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\com.google.gmail\\src\\test\\resources\\TestData\\TestDataFromExcel.xlsx");
		 FileInputStream fis=new FileInputStream(f);
		 
		//2. get the 1st sheet from workbook.
		  Workbook  wb = WorkbookFactory.create(fis);
		   Sheet sh = wb.getSheetAt(0);
		          
		//3. get the row count from the sheet.
		int  rownum=sh.getPhysicalNumberOfRows();// this will give the total no of rows in the sheet //4
		
		//4. get the column count from the sheet.
		  int colnum= sh.getRow(0).getLastCellNum(); // this will give the total no of columns in the sheet //3
		  
		//5. create a 2D Array with the row count and column count
		  Object[][] data=new Object[rownum-1][colnum];
				  	  
		//6. Read the data from the sheet and store it in a 2D Array.
		  for (int i=1;i<rownum;i++) //start from 1 to skip header row
		  {
			  for(int j=0;j<colnum;j++)  // start from zero to include all columns
			  {
				  try
				  {
					  DataFormatter df=new DataFormatter();//format the cell value
				        data[i-1][j]=df.formatCellValue(sh.getRow(i).getCell(j));
				  }
				   catch(Exception e)
				  {
					  data[i-1][j] = "";
					  System.out.println("Error reading row "+i+ " :" +e.getMessage());
					  
				  }
			  }
		  }
	   fis.close(); //close the file input stream
	   wb.close(); //close the workbook
	   return data; // return the 2D Array
	}		
	@Test(priority=1,dataProvider="testdata")
	  public void method1(String x, String y, String z)
	  {
		String concat= x+" " +y+" " +z;
		System.out.println(concat);
	  }
}
	


