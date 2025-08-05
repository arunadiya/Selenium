package seleniumex;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class tutorialwebtable {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
     	driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/span[1]/button")).click();
     	Thread.sleep(2000);
     	driver.findElement(By.xpath("//*[@id=\"firstname\"]")).sendKeys("karthika");
     	driver.findElement(By.xpath("//*[@id=\"lastname\"]")).sendKeys("lakshmikanth");
     	driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("karthika@gmail.com");
     	driver.findElement(By.xpath("//*[@id=\"age\"]")).sendKeys("3499");
     	driver.findElement(By.xpath("//*[@id=\"salary\"]")).sendKeys("12345678910123456789086439");
     	driver.findElement(By.xpath("//*[@id=\"deparment\"]")).sendKeys("automation");
     	driver.findElement(By.xpath("//*[@id=\"RegisterForm\"]/div[2]/input")).click();
     	driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[1]/td[7]/a[1]")).click();
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[1]/div/input")).sendKeys("ald");
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[2]/input")).click();
     
	}

 
		
		
}

		


