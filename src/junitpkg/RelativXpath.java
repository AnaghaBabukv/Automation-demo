package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativXpath {
	ChromeDriver driver;
	@Before
	public void setup(){
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	@Test
	public void loginKerpro() {
		driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@name='upass']")).sendKeys("abc@123");
		driver.findElement(By.xpath("//input[@type='button']")).click();
	}

}
