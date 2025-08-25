package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "AllData")
	public String[][] AllDataProvider() {

		String fName = System.getProperty("user.dir") + "//Test Data//Test Data.xlsx";

		int ttRowCnt = ReadExcelFile.getRowCount(fName, "Sheet1");

		int ttColCnt = ReadExcelFile.getColCount(fName, "Sheet1");

		String userData[][] = new String[ttRowCnt-1][ttColCnt];

		for (int rowNo = 1; rowNo < ttRowCnt; rowNo++) {

			for (int colNo = 0; colNo < ttColCnt; colNo++) {

				userData[rowNo - 1][colNo] = ReadExcelFile.getCellValue(fName, "Sheet1", rowNo, colNo);
			}
		}
		return userData;
		
	}
		

		@DataProvider(name = "UserNameData")
		public String[] UserNameDataProvider() {

			String fName = System.getProperty("user.dir") + "//Test Data//Test Data.xlsx";

			int ttRowCnt = ReadExcelFile.getRowCount(fName, "Sheet1");

	//		int ttColCnt = ReadExcelFile.getColCount(fName, "Sheet1");

			String userNameData[] = new String[ttRowCnt];

			for (int rowNo = 1; rowNo <= ttRowCnt; rowNo++) {

				userNameData[rowNo-1]=ReadExcelFile.getCellValue(fName, "Sheet1", rowNo, 1);
			}
			return userNameData;
	}
}
