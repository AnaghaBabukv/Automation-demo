package workpg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RediffTask {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.rediff.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void login() {
		driver.findElement(By.xpath("html[1]/body[1]/div[1]/div[1]/div[4]/p[2]/a[2]")).click();
		driver.findElement(By.xpath("//input[contains(@type,'text')]")).sendKeys("Anagh");
		driver.findElement(By.xpath("//input[contains(@id,'login')]")).sendKeys("abc123");
		driver.findElement(By.id("newpasswd")).sendKeys("ann000");
		driver.findElement(By.id("newpasswd1")).sendKeys("ann000");
		
		//dropdown handiling
		WebElement day=driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		Select daydtls=new Select(day);
		daydtls.selectByValue("17");
		
		WebElement month=driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		Select mnthdtls=new Select(month);
		mnthdtls.selectByVisibleText("MAY");
		
		WebElement year=driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
		Select yeardtls=new Select(year);
		yeardtls.selectByValue("2005");
		
		
		//radio button 
		driver.findElement(By.xpath("//input[contains(@value,'f')]")).click();
		
		//dropdown fore country
		WebElement country=driver.findElement(By.xpath("//*[contains(@id,'country')]"));
		Select countrydtls=new Select(country);
		countrydtls.selectByValue("99");
		
		//dropdown for city
		WebElement city=driver.findElement(By.xpath("//*[contains(@name,'city')]"));
		Select citydtls=new Select(city);
		citydtls.selectByValue("Cochin");
		
		driver.findElement(By.xpath("//input[contains(@type,'email')]")).sendKeys("anagha@gmail.com");
		driver.findElement(By.xpath("//*[contains(@id,'mobno')]")).sendKeys("9078675434");
		
		//total number of links
		List<WebElement>li=driver.findElements(By.tagName("a"));
		System.out.println("print total number of link ="+li.size());
		
		//logo verification
		WebElement logo=driver.findElement(By.xpath("html[1]/body[1]/div[1]/div/div[1]/a/img"));
		if(logo.isDisplayed())
		{
			System.out.println("logo is displayed");
		}
		else
		{
			System.out.println("logo os not displayed");
		}
		
		
	
		
		
		
		
	}

}
