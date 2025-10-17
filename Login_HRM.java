import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Login_HRM {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();	
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\Kanav\\\\Downloads\\\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(2000);
	driver.findElement(By.name("username")).sendKeys("Admin");//for username.
	driver.findElement(By.name("password")).sendKeys("admin123");//for password.
	driver.findElement(By.className("oxd-button")).click();//for clicking on signin button.
	// for navigating the page to My Info.
	driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewPersonalDetails/empNumber/7");
	Thread.sleep(2000); //timmer for 2 seconds.
	WebElement first =driver.findElement(By.xpath("//input[@placeholder='First Name']"));// for first name.
	first.sendKeys(Keys.CONTROL+"a");// selecting the default texts.
	first.sendKeys(Keys.DELETE);// deleting the default texts.
	Thread.sleep(2000);
	first.sendKeys("Puneet");// for new text.
	Thread.sleep(2000);
	WebElement second =driver.findElement(By.xpath("//input[@placeholder='Middle Name']"));// for middle name
	second.sendKeys(Keys.CONTROL+"a");
	second.sendKeys(Keys.DELETE);
	Thread.sleep(2000);
	second.sendKeys("K");
	Thread.sleep(2000);
	WebElement third=driver.findElement(By.xpath("//input[@placeholder='Last Name']"));//for last name.
	third.sendKeys(Keys.CONTROL+"a");
	third.sendKeys(Keys.DELETE);
	Thread.sleep(2000);
	third.sendKeys("Kumar");
	Thread.sleep(2000);
	//for Employee Id.
	WebElement fourth=driver.findElement(By.xpath("//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='orangehrm-card-container']/div[@class='orangehrm-edit-employee']/div[@class='orangehrm-edit-employee-content']/div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']/form[@class='oxd-form']/div[@class='oxd-form-row']/div[1]/div[1]/div[1]/div[2]/input[1]"));
	fourth.sendKeys(Keys.CONTROL+"a");
	fourth.sendKeys(Keys.DELETE);
	fourth.sendKeys("Puneet@123");
	//for other Employee Id
	WebElement emp=driver.findElement(By.xpath("//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='orangehrm-card-container']/div[@class='orangehrm-edit-employee']/div[@class='orangehrm-edit-employee-content']/div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']/form[@class='oxd-form']/div[@class='oxd-form-row']/div[@class='oxd-grid-3 orangehrm-full-width-grid']/div[2]/div[1]/div[2]/input[1]"));
	emp.sendKeys(Keys.CONTROL+"a");
	emp.sendKeys(Keys.DELETE);
	emp.sendKeys("Puneetk456");
	//for License number.
	WebElement li=driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/div[2]/div[1]/div[1]/div[2]/input[1]"));
	li.sendKeys(Keys.CONTROL+"a");
	li.sendKeys(Keys.DELETE);
	Thread.sleep(2000);
	li.sendKeys("HP1234567");
	//For license expiry date.
	driver.findElement(By.xpath("//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='orangehrm-card-container']/div[@class='orangehrm-edit-employee']/div[@class='orangehrm-edit-employee-content']/div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']/form[@class='oxd-form']/div[@class='oxd-form-row']/div[@class='oxd-grid-3 orangehrm-full-width-grid']/div[2]/div[1]/div[2]/div[1]/div[1]/input[1]")).click();
	driver.findElement(By.xpath("//label[normalize-space()='Male']")).click();//for Gender.
	driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();//for add attachments.
	driver.findElement(By.xpath("//textarea[@placeholder='Type comment here']")).sendKeys("Thankyou");//for summary.
	//to save My info.
	driver.findElement(By.xpath("//div[@class='orangehrm-attachment']//button[@type='submit'][normalize-space()='Save']")).click();
	
	}
}
