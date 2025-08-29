import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GoogleHome {
	
	 private WebDriver driver;

	    @FindBy(name = "q")
	    private WebElement searchBox;

	    @FindBy(linkText = "Images")
	    private WebElement imagesLink;

	    public GoogleHome(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    
	    public void navigate() {
	    	driver.get("https://www.google.com");
	    }

	    public void search(String query) {
	        searchBox.sendKeys(query + Keys.ENTER);
	    }

	    public void goToImages() {
	        imagesLink.click();
	    }

}
