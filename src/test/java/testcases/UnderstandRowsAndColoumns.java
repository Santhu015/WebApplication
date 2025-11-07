package testcases;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import utilities.ExcelUtility;

public class UnderstandRowsAndColoumns {

	public static void main(String[] args) throws IOException {

		String path = System.getProperty("user.dir") + "/testdata/opencartdata.xlsx";

		ExcelUtility xlutil = new ExcelUtility(path);

		int totalrow = xlutil.getrowcount("Sheet1");
		int totalcoloumns = xlutil.getcellcount("Sheet1", 0);

		System.out.println(totalrow);
		System.out.println(totalcoloumns);

		for (int i = 0; i <= totalrow; i++) {
			for (int j = 0; j <= totalcoloumns; j++) {

				String data = xlutil.getcelldata("Sheet1", i, j);
				System.out.print(data + " ");
			}
			System.out.println();
		}

	}

}
