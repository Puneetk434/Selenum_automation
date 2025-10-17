import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Netflix_practice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	   driver.get("https://www.netflix.com/in/login");
	   //Thread.sleep(1000);
	  driver.manage().window().maximize();
	   driver.findElement(By.id(":r0:")).sendKeys("abc12@gmail.com");
	   //driver.findElement(By.xpath("//input[@id=':r3:']")).sendKeys("Admin@1998");
	   //driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
	}

}
