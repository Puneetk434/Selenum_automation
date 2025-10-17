import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class x_path {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
driver.get("https://rahulshettyacademy.com/locatorspractice/");
driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("Admin");//for username.
driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Admin@123");//for password.
driver.findElement(By.xpath("//label[normalize-space()='Remember my username']")).click();//checkbox for remember username.
driver.findElement(By.xpath("//input[@id='chkboxTwo']")).click();// for checkbox terms and privacy policy.
driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();//for signin button.
	
	}

}
