
package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ListFormat.Style;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;

public class Excel_utils {

	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static CellStyle style;
	String path;

	// all methods are not static so we need to create object of this class
	// when u create the object of this class the below constructor will invoke we
	// specify the execl file path
	
	public Excel_utils(String path) {

		this.path = path;

	}

	// finding number of rows
	public int getRowCount(String sheetName) throws IOException {

		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sheet = wb.getSheet(sheetName);
		int rowcount = sheet.getLastRowNum();

		fi.close();
		wb.close();

		return rowcount;

	}

	// finding number of cells

	public int getCellCount(String sheetName, int rownum) throws IOException {

		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sheet = wb.getSheet(sheetName);
		int cellcount = sheet.getRow(rownum).getLastCellNum();

		fi.close();
		wb.close();

		return cellcount;

	}

	// reading particular the data
	public String readData(String sheetName, int rownum, int cellnum) throws IOException {

		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sheet = wb.getSheet(sheetName);

		cell = sheet.getRow(rownum).getCell(cellnum);

		String data;

		try {

			DataFormatter formatter = new DataFormatter();

			data = formatter.formatCellValue(cell);

		} catch (Exception e) {
			data = "";
		}
		fi.close();
		wb.close();
		return data;

	}

	// read multiple data---- we call the above method inside the loop

	// write data

	public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException

	{

		File xlfile = new File(path);

		if (!xlfile.exists())// If file not exists then create new file

		{

			wb = new XSSFWorkbook();

			fo = new FileOutputStream(path);

			wb.write(fo);

			fi = new FileInputStream(path);

			wb = new XSSFWorkbook(fi);

			if (wb.getSheetIndex(sheetName) == -1) // If sheet not exists then create new Sheet

				wb.createSheet(sheetName);

			sheet = wb.getSheet(sheetName);

			if (sheet.getRow(rownum) == null) // If row not exists then create new Row

				sheet.createRow(rownum);

			row = sheet.getRow(rownum);

			cell = row.createCell(colnum);

			cell.setCellValue(data);

			fo = new FileOutputStream(path);

			wb.write(fo);

			wb.close();

			fi.close();

			fo.close();

		}
	}

	public void fillGreenColor(String path, String sheetName, int rownum, int cellnum) throws IOException {

		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sheet = wb.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(cellnum);

		style = wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		cell.setCellStyle(style);
		fo = new FileOutputStream(path);

		wb.write(fo);
		wb.close();

	}

	public void fillRedColor(String sheetName, int rownum, int cellnum) throws IOException {

		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sheet = wb.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(cellnum);

		style = wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		cell.setCellStyle(style);
		fo = new FileOutputStream(path);

		wb.write(fo);
		wb.close();

	}

}
