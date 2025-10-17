import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class i_frame_drag_drop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://jqueryui.com/droppable/");
	WebElement iframe= driver.findElement(By.className("demo-frame"));
	driver.switchTo().frame(iframe);
	//drag
	WebElement drag=driver.findElement(By.xpath("//div[@id='draggable']"));
	//drop
	WebElement drop=driver.findElement(By.xpath("//div[@id='droppable']"));
Thread.sleep(1000);
	//actions
	Actions ac=new Actions(driver);
	//perform
	ac.dragAndDrop(drag,drop).perform();
	}

}
