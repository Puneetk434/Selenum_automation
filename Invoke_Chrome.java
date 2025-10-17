import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Invoke_Chrome {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
 // WebDriver= class
		//driver=object
		//chromedriver:-method,but method name will be browser open name.
		System.setProperty("webdrive.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	}

}
