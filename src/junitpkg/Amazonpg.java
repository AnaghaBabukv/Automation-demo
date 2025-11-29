package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonpg {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/mobile-phones/b/?ie=UTF8&node=1389401031&ref_=nav_cs_mobiles");
		driver.manage().window().maximize();
	}
	@Test
	public void amzon() {
		driver.findElement(By.xpath("//input[contains(@type,'text')]")).sendKeys("mobile");
		driver.findElement(By.xpath("//input[contains(@type,'submit')]")).click();
	}

}
