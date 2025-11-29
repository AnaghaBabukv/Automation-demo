package junitpkg;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFb {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	
		}
	@Test
	public void loginFb() {
		driver.findElement(By.id("email")).sendKeys("annnkkk@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("ann@123");
		driver.findElement(By.name("login")).click();
	}
	@After
	public void close() {
		driver.close();
	}


}
