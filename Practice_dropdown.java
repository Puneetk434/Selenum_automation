import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practice_dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
		driver.get("https://practice.expandtesting.com/dropdown");
		driver.manage().window().maximize();
		WebElement ab=driver.findElement(By.id("dropdown"));
		Select dr=new Select(ab);
		dr.selectByIndex(2);
		WebElement abb=driver.findElement(By.id("elementsPerPageSelect"));
		Select cd=new Select(abb);
		cd.selectByContainsVisibleText("100");
		WebElement ct=driver.findElement(By.id("country"));
		Select ctr=new Select(ct);
		ctr.selectByIndex(14);
	}

}
