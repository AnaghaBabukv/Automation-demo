package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HalfAbsalHalfRelative {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void logredf() {
		driver.findElement(By.xpath("//*[contains(@method,'post')]/div/div[7]/div/input")).sendKeys("1345@er");
	}

}
