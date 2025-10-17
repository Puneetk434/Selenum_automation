import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Calander_practice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
        driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
        driver.manage().window().maximize();
        Actions ac=new Actions(driver);
        ac.scrollByAmount(0, 300).perform();
       Thread.sleep(1000);
        //First date
        driver.findElement(By.id("first_date_picker")).click();
        driver.findElement(By.xpath("//a[normalize-space()='15']")).click();
        //Second date
        Thread.sleep(1000);
        driver.findElement(By.id("second_date_picker")).click();
        driver.findElement(By.xpath("//a[normalize-space()='17']")).click();
        //Third date
        Thread.sleep(1000);
        driver.findElement(By.id("third_date_picker")).click();
        driver.findElement(By.xpath("//a[normalize-space()='20']")).click();
        //Fourth date
        Thread.sleep(1000);
        driver.findElement(By.id("fourth_date_picker")).click();
        driver.findElement(By.xpath("//a[normalize-space()='23']")).click();
        //Fifth date
        Thread.sleep(1000);
        driver.findElement(By.id("fifth_date_picker")).click();
        driver.findElement(By.xpath("//a[normalize-space()='4']")).click();
        //Sixth date
        Thread.sleep(1000);
        driver.findElement(By.className("ui-datepicker-trigger")).click();
        driver.findElement(By.xpath("//a[normalize-space()='31']")).click();
	}

}
