package base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseTest {
	
	public  Properties prop;
	public WebDriver driver;
	
	public BaseTest() {
		prop = new Properties();
		try {
			FileInputStream fis = new FileInputStream("C:\\Users\\Ilang\\eclipse-workspace\\practutorialninja\\confiq\\confiq.properties");
			prop.load(fis);
		}  catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public WebDriver initBrowser(String browsername) {
		if(browsername.equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver();
		} else if(browsername.equalsIgnoreCase("firefox")){
			driver= new FirefoxDriver();
		}else {
			System.out.println("please check the browser name");
		}
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	
	
}
