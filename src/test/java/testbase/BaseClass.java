package testbase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Properties p;

	@BeforeClass(groups = { "sanity", "regression", "master", "datadriven" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String br) throws IOException {

		p = new Properties();

		FileReader file = new FileReader("./src/test/resources/config.properties");
		p.load(file);

		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {

			DesiredCapabilities capabilities = new DesiredCapabilities();

			if (os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN10);
			} else if (os.equalsIgnoreCase("linux")) {
				capabilities.setPlatform(Platform.LINUX);
			} else if (os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("Invalid Operating System");
				return;
			}

			switch (br.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
			case "firefox":
				capabilities.setBrowserName("firefox");
				break;
			default:
				System.out.println("InValid Browser");
				return;
			}

			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);

		}

		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch (br.toLowerCase()) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			default:
				System.out.println("Invalid Browser");
				return;
			}
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appurl"));
	}

	@AfterClass(groups = { "sanity", "regression", "master", "datadriven" })
	public void teardown() {
		driver.close();
	}

	public String Capturescreen(String tname) {

		String timestamp = new SimpleDateFormat("YYYY.MM.dd.HH.MM.ss").format(new Date());

		String targetfilepath = System.getProperty("user.dir") + "/screenshots/" + tname + timestamp + ".png";

		File targetfile = new File(targetfilepath);

		TakesScreenshot ts = (TakesScreenshot) driver;

		File sourcefile = ts.getScreenshotAs(OutputType.FILE);

		sourcefile.renameTo(targetfile);

		return targetfilepath;
	}

	public String randomstringgen() {
		String randomstring = RandomStringUtils.randomAlphabetic(8);
		return randomstring;
	}

	public String randomnumericgen() {
		String randomnum = RandomStringUtils.randomNumeric(10);
		return randomnum;
	}

	public String randomalphanumericgen() {
		String randomalphanumeric = RandomStringUtils.randomAlphanumeric(10);
		return randomalphanumeric + "@gmail.com";
	}

}
