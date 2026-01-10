package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class Dataproviders {

	// read the data from excel sheet and store into 2d array 
	
	@DataProvider(name = "Logindata")
	public String[][] getdata() throws IOException {

		String path = ".\\testData\\openCart_LoginData.xlsx";//store the excel location to variable

		Excel_utils util = new Excel_utils(path);//create object  for Excel_utils file
		
		int rowCount = util.getRowCount("Sheet1");
		int cellCount = util.getCellCount("Sheet1", 1);

		String logindata[][] = new String[rowCount][cellCount];//created 2d array which can store the  excel data

		for (int r = 1; r <= rowCount; r++) //rows--- 0 is  header so row number starts from 1
		{

			for (int c = 0; c < cellCount; c++) //columns
			{

				//at the time of storing data into 2d array r-1 because array index starts from 0
				logindata[r - 1][c] = util.readData("Sheet1", r, c);//read the data from excel file and store into  array

			}

		}

		return logindata;// Returning 2d arary
	}

}
