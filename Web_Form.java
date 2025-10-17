import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Web_Form {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
driver.get("https://www.selenium.dev/selenium/web/web-form.html");
driver.manage().window().maximize();
driver.findElement(By.xpath("//input[@id='my-text-id']")).sendKeys("Testuser");//For TextID.
Thread.sleep(1000);
driver.findElement(By.xpath("//input[@name='my-password']")).sendKeys("User@123");//For Password.
Thread.sleep(1000);
driver.findElement(By.xpath("//textarea[@name='my-textarea']")).sendKeys("This is a Automation testing class.");//For Textarea.
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@name='my-readonly']")).click();//For random click.
driver.findElement(By.partialLinkText("Return ")).click();//For links.
Thread.sleep(2000);
driver.navigate().to("https://www.selenium.dev/selenium/web/web-form.html");//For navigate.
Thread.sleep(2000);
WebElement sel=driver.findElement(By.name("my-select"));//for dropdown(select)
Select drop=new Select(sel);
drop.selectByIndex(2);
driver.findElement(By.xpath("//input[@placeholder='Type to search...']")).sendKeys("New York");//for dropdown.
Thread.sleep(2000);
//File uploading
driver.findElement(By.xpath("//input[@name='my-file']")).sendKeys("C:\\Users\\Kanav\\Desktop\\Software Testing 2025\\Bug reports\\bug report 6.docx");
Thread.sleep(2000);
driver.findElement(By.id("my-check-2")).click();//for default checkbox.
Thread.sleep(2000);
driver.findElement(By.id("my-radio-2")).click();//for radio button.
Thread.sleep(2000);
driver.findElement(By.name("my-colors")).sendKeys("B2FF66");//Color Picker
driver.findElement(By.name("my-date")).click();//for date picker.
Thread.sleep(2000);
WebElement slider=driver.findElement(By.name("my-range"));//Slider.
Actions slid=new Actions(driver);
slid.clickAndHold(slider).moveByOffset(80, 0).perform();
driver.findElement(By.xpath("//td[normalize-space()='15']")).click();
driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();//for Submit button.
	}
}
