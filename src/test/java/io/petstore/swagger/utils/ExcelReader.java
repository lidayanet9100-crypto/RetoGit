package io.petstore.swagger.utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

public class ExcelReader {

    public static Map<String, String> readRow(String path, String sheetName, int rowNumber) {

        Map<String, String> data = new HashMap<>();

        try {

            FileInputStream file = new FileInputStream(
                    System.getProperty("user.dir") + "/src/test/resources/data/UserData.xlsx"
            );
            Workbook workbook = WorkbookFactory.create(file);

            Sheet sheet = workbook.getSheet(sheetName);

            Row header = sheet.getRow(0);
            Row row = sheet.getRow(rowNumber);

            for (int i = 0; i < header.getLastCellNum(); i++) {

                String key = header.getCell(i).getStringCellValue();

                Cell cell = row.getCell(i);

                String value;

                if (cell.getCellType() == CellType.NUMERIC) {
                    value = String.valueOf((int) cell.getNumericCellValue());
                } else {
                    value = cell.toString();
                }


                data.put(key, value);
            }

            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }
}