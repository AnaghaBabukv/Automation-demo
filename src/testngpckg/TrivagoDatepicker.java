package testngpckg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TrivagoDatepicker {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.trivago.in/");
	}
	@Test
	public void datePicker() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div/button[2]/span/span[2]/span[1]")).click();
		datePickMethod("January 2026","15");
		
	
	}
	private void datePickMethod(String expmnth, String expdate) {
		while(true)
		{
			String mnth=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div")).getText();
			if(mnth.equals(expmnth))
			{
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/h3")).click();
				
			}
			List<WebElement> dates=driver.findElements(By.xpath("//*[@id=\"overlay-root\"]/div/section/main/div/div/div/div[2]/div[3]/div"));
			for (WebElement temp:dates)
			{
				String datetext=temp.getText();
				if(datetext.equals(expdate))
				{
					temp.click();
					break;
				}
		}
	
		
		}
	}
}

	



