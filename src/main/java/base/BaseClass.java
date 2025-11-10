package base;

import java.io.IOException;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import utils.ReadExcel;

public class BaseClass extends AbstractTestNGCucumberTests {
	
	private static final  ThreadLocal<ChromeDriver> driver = new ThreadLocal<ChromeDriver>();
	
	public void setDriver(ChromeDriver chromeDriver) {
	    driver.set(chromeDriver);
	}

	public ChromeDriver getDriver() {
	    return driver.get();
	}
	
	
	public String filename;

	@BeforeMethod
	public void preConditions() {

		ChromeOptions co = new ChromeOptions();
        co.addArguments("--guest");

        setDriver(new ChromeDriver(co)); // pass the driver to ThreadLocal

        getDriver().manage().window().maximize();
        getDriver().get("https://www.saucedemo.com/");
    }
	

	@AfterMethod
	public void postConditions() {
		getDriver().close();

	}
	
	@DataProvider(name = "fetchdata")
	public String[][] getdata() throws IOException 
	{
	
	  return ReadExcel.readData(filename);
	

   }

}
