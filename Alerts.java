import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
	//Alerts:- Three types
	//1.simple,2.confirmations,3.prompt.
	//driver.findElement(By.id("alertBox")).click();
	//driver.findElement(By.id("confirmBox")).click();
	driver.findElement(By.id("promptBox")).click();
	Alert simple = driver.switchTo().alert();
	Thread.sleep(1000);
	simple.sendKeys("OK");
	System.out.println(simple.getText());
	simple.accept();
	//for OK=accept,for Cancel=dismiss)
	}
}
