package testng.day3;

import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

    public static void main(String[] args) throws IOException {

        XSSFWorkbook workBook = new XSSFWorkbook("./Data/CreateLead.xlsx");
        XSSFSheet sheet = workBook.getSheetAt(0);

        XSSFRow rowNum1 = sheet.getRow(1);
        XSSFCell cellNo1 = rowNum1.getCell(0);
        String cellValueA2 = cellNo1.getStringCellValue();
        System.out.println("Value at A2: " + cellValueA2);

        int totalRow = sheet.getLastRowNum();
        short totalColumn = rowNum1.getLastCellNum();

        for (int i = 0; i <= totalRow; i++) {
            XSSFRow row = sheet.getRow(i);
            for (int j = 0; j < totalColumn; j++) {
                String cellValue = row.getCell(j).getStringCellValue();
                System.out.println(cellValue);
            }
        }

        workBook.close();
    }
}