package junitpkg;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffXPathpg {
	ChromeDriver driver;
	@Before
	public void setup(){
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
	}
	@Test
	public void loginRediff() {
		driver.findElement(By.xpath("html[1]/body[1]/div[2]/div[1]/div/div[2]/div[2]/form/div[1]/div/input")).sendKeys("may@gmail.com");
		driver.findElement(By.xpath("html[1]/body[1]/div[2]/div[1]/div/div[2]/div[2]/form/div[2]/div/input")).sendKeys("maya!123");
		driver.findElement(By.xpath("html[1]/body[1]/div[2]/div[1]/div/div[2]/div[2]/form/button")).click();
	}
	@After
	public void teardown() {
		driver.close();
	}

}
