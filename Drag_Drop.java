import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_Drop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://the-internet.herokuapp.com/drag_and_drop");
	//drag
	WebElement drg = driver.findElement(By.xpath("//div[@id='column-a']"));
   //drop
	WebElement dro= driver.findElement(By.xpath("//div[@id='column-b']"));	
	Actions act=new Actions(driver);
	Thread.sleep(1000);
	act.dragAndDrop(dro, drg).perform();
	}

}
