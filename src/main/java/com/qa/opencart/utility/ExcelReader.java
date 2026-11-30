package com.qa.opencart.utility;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelReader {

    private static Workbook book;
    private static Sheet sheet;

    private static String TEST_DATA_PATH = "./src/test/resources/TestData/testdata.xlsx";

    public static Object[][] getTestData(String sheetName) {

        Object data[][] = null;

        try {
            FileInputStream fileInputStream = new FileInputStream(TEST_DATA_PATH);

            book = WorkbookFactory.create(fileInputStream);
            sheet = book.getSheet(sheetName);

            int row = sheet.getLastRowNum();
            int column = sheet.getRow(0).getLastCellNum();
            System.out.println("Rows :: " + row);
            System.out.println("Columns :: " + column);

            data = new Object[row][column];

            for (int i = 0; i < row; i++) {
                for (int j = 0; j < column; j++) {
                    data[i][j] = sheet.getRow(i + 1).getCell(j).toString();
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InvalidFormatException e) {
            throw new RuntimeException(e);
        }
        return data;

    }

}
