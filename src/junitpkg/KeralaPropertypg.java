package junitpkg;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPropertypg {
	ChromeDriver driver;
	@Before
	public void keralaProperty() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void loginKb() {
		driver.findElement(By.id("ulogin")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("upass")).sendKeys("abc@123");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	@After
	public void teardown() {
		driver.close();
	}

}
