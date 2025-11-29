package testngpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Amazonpg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void mouseevens() {
		WebElement mouse=driver.findElement(By.xpath("//*[contains(@id,'navbar')]/div[1]/div[1]/div[3]/div/div[2]/a/div/span"));
		Actions act=new Actions(driver);
		act.moveToElement(mouse);
		act.perform();
	}

}
