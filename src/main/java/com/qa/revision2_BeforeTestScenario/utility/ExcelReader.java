package com.qa.revision2_BeforeTestScenario.utility;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelReader {

    private Workbook book;
    private Sheet sheet;


    public void getTestData(String sheetName) {

        Object[][] data = null;

        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream("src/main/resources/testData.xlsx");
            book = WorkbookFactory.create(fileInputStream);
            sheet = book.getSheet(sheetName);

            int row = sheet.getLastRowNum();
            int col = sheet.getRow(0).getLastCellNum();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InvalidFormatException e) {
            throw new RuntimeException(e);
        }


    }

}
