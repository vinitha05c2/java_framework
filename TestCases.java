package testcomponents;

import java.util.List;
import java.util.Map;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.ExcelUtils;

public class TestCases extends BaseClass {

	@DataProvider(name = "excelData")
	public Object[][] excelDataProvider() {
		List<Map<String, String>> dataList = ExcelUtils.getExcelData("TestSheet");
		Object[][] data = new Object[dataList.size()][1];
		for (int i = 0; i < dataList.size(); i++) {
			data[i][0] = dataList.get(i);
		}
		return data;
	}

	@Test()
	public void loginTest() throws InterruptedException {
		lp.verifyWelcomeLoginScreen();
		lp.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
		System.out.println("Done loginTest");
	}

	@Test()
	public void VerifySearchWithValidData() throws InterruptedException {
		lp.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
		bslp.verifySearchField();
		System.out.println("Done VerifySearchWithValidData");
	}

	@Test()
	public void verifyRowsPerPageUponDropdownSelection() throws InterruptedException {
		lp.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
		bslp.verifyRowsPerPage();
		System.out.println("Done verifyRowsPerPageUponDropdownSelection");
	}

	@Test(dataProvider = "excelData")
	public void verifyGotoStorePresence(Map<String, String> rowData) throws InterruptedException {
		lp.login(rowData.get("username"), rowData.get("password"));
		bslp.verifyGoToStore(rowData.get("gotostoreTextField"));
		System.out.println("Done verifyGotoStorePresence");
	}
}
