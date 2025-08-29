import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GoogleImages {
	
	private WebDriver driver;
	
	@FindBy(name = "q")
    private WebElement searchBox;

    public GoogleImages(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openImagesPage() {
        driver.navigate().to("https://www.google.com/imghp");
    }

    public void searchImage(String query) {
        searchBox.sendKeys(query);
        searchBox.submit();
    }

}
