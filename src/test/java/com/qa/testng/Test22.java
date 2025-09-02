package com.qa.testng;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class Test22 {
	@DataProvider(name="testdata")
	public Object[][] testdatamethod() throws Exception
	{
		Object[][] x=new Object[4][4];// as per test data file
		//1. Get the read permission for the file
		File f= new File("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\com.google.gmail\\src\\test\\resources\\TestData\\TestDatafromNotepad.txt");
		FileReader fr= new FileReader(f);

		//2. get the file from hard disk to RAM Memory
		BufferedReader br= new BufferedReader(fr);

		//3. read the data from notepad line by line and store the data in 2D array
		String line;
		int row=0;
		while((line=br.readLine())!=null)
		{
			String[] pieces=line.split(",");
			int col=0;// column index starts with zero

			for( String y :pieces)
			{
				x[row][col]=y;
				col++; // next column
			}
			row++;
		}
		fr.close();//close the filereader
		br.close(); // close the file
		return x;    // return  the 2D Array			

	}
	@Test(priority=1,dataProvider="testdata")
	public void method1(String x,String y,String z, String w)
	{
		String concat=x+","+y+","+z+"," +w;
		System.out.println(concat);
	}



}
