package seleniumex;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Apptest4 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testsheepnz.github.io/BasicCalculator.html");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)", "");
		driver.findElement(By.xpath("//*[@id=\"number1Field\"]")).click();
		driver.findElement(By.id("number1Field")).sendKeys("5");
		driver.findElement(By.xpath("//*[@id=\"number2Field\"]")).click();
		driver.findElement(By.id("number2Field")).sendKeys("2");
		driver.findElement(By.xpath("//*[@id=\"selectOperationDropdown\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"calculateButton\"]")).click();
		
		
		
				// TODO Auto-generated method stub

	}

}
