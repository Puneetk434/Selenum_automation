import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scroll_method {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();	
	System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\Kanav\\\\Downloads\\\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://www.tpointtech.com/");
	Actions act=new Actions(driver);
	act.scrollByAmount(0, 2000).perform(); // Scrolling from top to bottom.
	Thread.sleep(2000);
    act.scrollByAmount(0, -2000).perform();
	}

}
