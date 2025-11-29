package testngpckg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Ebaypg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
	}
	@Test
	public void mouse() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement elec=driver.findElement(By.xpath("//*[contains(@role,'main')]/div[1]/div/div[1]/ul/li[3]/a"));
//		WebElement smart=driver.findElement(By.xpath("//*[contains(@role,'main')]/div[1]/div/div[1]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"));
		
		Actions act=new Actions(driver);
		act.moveToElement(elec).perform();
		//explicit wait
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@role,'main')]/div[1]/div/div[1]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));//implicit wait--dynamic--global
//		smart.click();
		
	}

}
