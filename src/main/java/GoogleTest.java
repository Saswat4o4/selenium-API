import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class GoogleTest {
	
	private WebDriver driver;
	
	public static WebDriver navigate() {
        WebDriver driver = DriverSetup.getWebDriver();
        return driver;
	}
	
	@Test
	public void homepagetest() {
		driver = navigate();
        GoogleHome homePage = new GoogleHome(driver);
        homePage.navigate();
        homePage.search("Selenium WebDriver");

	}
	
	@Test
	public void imagepagetest() {
        GoogleImages imagesPage = new GoogleImages(driver);
        imagesPage.openImagesPage();
        imagesPage.searchImage("Selenium Logo");

	}
	
	@Test
	public void teardown() {
        driver.quit();
    }
	

}
