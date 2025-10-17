import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Static_dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();//for departure city.
		driver.findElement(By.xpath("//a[normalize-space()='Amritsar (ATQ)']")).click();//for selecting departure city.
		Thread.sleep(2000);
		driver.findElement(By.id("ctl00_mainContent_ddl_destinationStation1_CTXT")).click();//for arrival city.
		Thread.sleep(2000);
		driver.findElement(By.xpath("//body[1]/form[1]/div[4]/div[2]/div[1]/div[5]/div[2]/div[2]/div[2]/div[3]/div[1]/div[3]/div[1]/div[2]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/div[3]/div[1]/div[1]/ul[2]/li[1]/a[1]")).click();//for selecting arrival city.
		//for selecting departure date.
		driver.findElement(By.id("ctl00_mainContent_view_date1")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//body[1]/div[1]/div[1]/table[1]/tbody[1]/tr[3]/td[3]/a[1]")).click();
		//for selecting  return date.
		driver.findElement(By.id("ctl00_mainContent_view_date2")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//body[1]/div[1]/div[1]/table[1]/tbody[1]/tr[4]/td[6]/a[1]")).click();
		//for selecting passenger.
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("hrefIncAdt")).click();
		driver.findElement(By.id("hrefIncChd")).click();
		//for selecting currency (Static dropdown).
		WebElement dd=driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		//webelement:-class,object:-dd.
		//whose tag name is <select>
		Select dropdown=new Select(dd);
		//1st method
		dropdown.selectByIndex(2);
		Thread.sleep(1000);
		// for clicking on search button.
	  driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
	  driver.findElement(By.xpath("//input[@id='ctl00_mainContent_btn_FindFlights']")).click();

}
}
