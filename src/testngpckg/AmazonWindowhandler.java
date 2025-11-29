package testngpckg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonWindowhandler {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
	}
	@Test
	public void amazonhndle() throws InterruptedException {
		
		
		String parentwindow=driver.getWindowHandle();
		System.out.println("parent window title"+driver.getTitle());
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("mobile");
		driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
		Set<String> allwindow=driver.getWindowHandles();
		for(String handle:allwindow)
		{
			if(!handle.equalsIgnoreCase(parentwindow))
			{
				driver.switchTo().window(handle);
				JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("window.scrollBy(0,100)","");
				Thread.sleep(1000);		
				driver.findElement(By.xpath("//*[@id=\"c0319387-3c44-492c-9799-cf5d828233f6\"]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2/span")).click();
				Thread.sleep(2000);
			
				
				driver.findElement(By.xpath("//*[@id=\"a-autoid-3-announce\"]")).click();
				driver.close();
				
			}
			driver.switchTo().window(parentwindow);
		}
		
		
	}

}
