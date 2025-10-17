import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		System.setProperty("webdrive.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://www.saucedemo.com/v1/inventory.html");// open a URL.
	driver.navigate().to("https://demoqa.com/");//to navigate to 2nd URL.
	Thread.sleep(5000);//Timer.
	driver.navigate().back();//to go back to 1st URL.
	Thread.sleep(5000);//Timer.
	driver.navigate().forward();//to back to 2nd URL.
	}
	
	}


