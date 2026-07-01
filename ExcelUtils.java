package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.InputStream;
import java.util.*;

public class ExcelUtils {

	public static List<Map<String, String>> getExcelData(String sheetName) {
		List<Map<String, String>> dataList = new ArrayList<>();

		try (InputStream file = ExcelUtils.class.getClassLoader().getResourceAsStream("TestBook.xlsx");
				Workbook workbook = new XSSFWorkbook(file)) {
			Sheet sheet = workbook.getSheet(sheetName);
			Row headerRow = sheet.getRow(0);
			
			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null)
					continue;

				Map<String, String> rowData = new HashMap<>();
				for (int j = 0; j < headerRow.getLastCellNum(); j++) {
					Cell keyCell = headerRow.getCell(j);
					Cell valueCell = row.getCell(j);

					String key = keyCell.getStringCellValue().trim();
					String value = (valueCell != null) ? valueCell.toString().trim() : "";

					rowData.put(key, value);
				}

				dataList.add(rowData);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return dataList;
	}
}
