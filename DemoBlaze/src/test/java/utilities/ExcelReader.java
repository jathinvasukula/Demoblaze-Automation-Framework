package utilities;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.*;

public class ExcelReader {

    static XSSFWorkbook workbook;

    static {

        try {

            FileInputStream fis = new FileInputStream(
            "/Users/jathin/Downloads/DemoBlaze/target/test-classes/TestData/Demodata.xlsx");

            workbook = new XSSFWorkbook(fis);

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    public static String getData(String sheetName,int row,int col) {

        XSSFSheet sheet = workbook.getSheet(sheetName);

        return sheet.getRow(row).getCell(col).toString();
    }

}