import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver_methods {

	public static void main(String[] args) {
WebDriver driver= new ChromeDriver();
System.setProperty("webdrive.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
driver.get("https://www.saucedemo.com/v1/inventory.html");//to hit url:-get url
System.out.println(driver.getTitle());//to get title:-getTitle
driver.close(); //to close browser
	}
	
	}


