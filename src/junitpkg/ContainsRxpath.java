package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsRxpath {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		
		
	}
	@Test
	public void logrediff() {
		driver.findElement(By.xpath("//input[contains(@type,'text')]")).sendKeys("abcc@gmail.com");
		driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
	}

}
