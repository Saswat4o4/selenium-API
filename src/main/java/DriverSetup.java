import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSetup {
	 public static WebDriver getWebDriver() {
	        System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe"); 
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--headless=new");
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        return driver;
	 }
}
