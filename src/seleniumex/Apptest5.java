package seleniumex;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Apptest5 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/iframe");
		Thread.sleep(1000);
		WebElement alertbox=driver.findElement(By.xpath("/html/body/div[4]/div/div"));
		System.out.println(alertbox.getText());
		
		driver.switchTo().frame("mce_0_irf");
		driver.switchTo().defaultContent();
		

	}

}
