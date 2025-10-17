import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Gecko_firefox {

	public static void main(String[] args) {
		// Firefox driver is also known as Gecko.
WebDriver driver=new FirefoxDriver();
System.setProperty("webdriver.gecko.driver", "C:\\Users\\Kanav\\Downloads\\geckodriver-v0.36.0-win-aarch64");
	}

}
