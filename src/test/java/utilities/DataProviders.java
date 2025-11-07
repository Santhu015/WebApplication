package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "LoginData")
	public String[][] getdata() throws IOException {

		String path = System.getProperty("user.dir") + "/testdata/opencartdata.xlsx";

		ExcelUtility xlutil = new ExcelUtility(path);

		int totalrow = xlutil.getrowcount("Sheet1");
		int totalcoloumns = xlutil.getcellcount("Sheet1", 0);

		String logindata[][] = new String[totalrow][totalcoloumns];

		for (int r = 1; r <= totalrow; r++) {
			for (int c = 0; c < totalcoloumns; c++) {
				logindata[r - 1][c] = xlutil.getcelldata("Sheet1", r, c);
			}
		}
		return logindata;

	}

}
