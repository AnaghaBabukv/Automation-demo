package testngpckg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AmazonTask {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.indiancoffeehouse.com/#");
		driver.manage().window().maximize();
	}
	@Test
	public void amazonTask() {
		WebDriverWait wait=new   WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement logo=driver.findElement(By.xpath("html/body/section[1]/div/div/div/div/a/img"));
		if(logo.isDisplayed())
		{
			System.out.println("logo is presented");
		}
		else
		{
			System.out.println("logo is not presented");
		}
		WebElement whowe=driver.findElement(By.xpath("html[1]/body/section[1]/div/div/div/nav/ul/li[2]/a"));
		Actions act=new Actions(driver);
		act.moveToElement(whowe).click();
		act.perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/section[1]/div/div/div/nav/ul/li[2]/ul/li[1]/a"))).click();
		String actt=driver.getTitle();
		String exp="indian coffee house";
		if(actt.equalsIgnoreCase(exp))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)","");
		driver.findElement(By.xpath("/html/body/footer/div/div/div[2]/a[7]/li")).click();
driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[1]")).sendKeys("anagha");

		driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[2]")).sendKeys("8978675646");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[3]")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/textarea")).sendKeys("cochin");
	
	
		
		
		
		
	}

}
