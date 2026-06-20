package org.example.utils;

import org.apache.poi.xssf.usermodel.XSSFShape;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Test2 {

    @Test
    public void test1() throws IOException {
        FileInputStream fis = new FileInputStream("jsnnssjs");
        XSSFWorkbook xsw = new XSSFWorkbook(fis);
        XSSFSheet sheet = xsw.getSheet("data");
        sheet.getRow(1).getCell(1).getStringCellValue();
    }

}
