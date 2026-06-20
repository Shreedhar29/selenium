package org.example.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtils {

    public static void createExcel() throws IOException {
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("userTestData");
        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("name");
        row.createCell(1).setCellValue("password");
        FileOutputStream fos = new FileOutputStream("userTestData.xlxs");
        wb.write(fos);
        fos.close();
        wb.close();
        System.out.println("excel created");

    }

    public static void readExcel() throws IOException {

        FileInputStream fis = new FileInputStream("userTestData.xlxs");
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        Sheet sheet = wb.getSheet("login page data");
        Row row = sheet.getRow(1);
        String cell = row.getCell(0).getStringCellValue();


    }

}
