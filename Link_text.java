import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_text {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://the-internet.herokuapp.com/");
	//link text:-locators
	//driver.//findElement(By.linkText("A/B Testing")).click();
	//Thread.//sleep(1000);
	//back script.
	//driver.navigate().back();
	driver.findElement(By.partialLinkText("A/B")).click();
	}
	

}
