import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Web_Forms {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://www.selenium.dev/selenium/web/web-form.html");
	//File uploading.
	driver.findElement(By.xpath("//input[@name='my-file']")).sendKeys("C:\\Users\\Kanav\\Documents\\bug report1.docx");
	//Color picker.
	driver.findElement(By.name("my-colors")).sendKeys("CCFFCC");
	//Slider
	WebElement slider=driver.findElement(By.name("my-range"));
	Actions slid=new Actions(driver);
	Thread.sleep(2000);
	slid.clickAndHold(slider).moveByOffset(70, 0).release().perform();
	}

}
