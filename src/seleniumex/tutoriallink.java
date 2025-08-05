package seleniumex;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class tutoriallink {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/broken-links.php");
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[2]/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[3]/a")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("/html/body/main/div/h4/a")).click();
 
		
		
		

	}

}
