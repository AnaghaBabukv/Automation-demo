package testngpckg;

import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class Assertionpg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
	}
	@Test
	public void titleVerification() {
		String actu=driver.getTitle();
		String exp="ebay";
		Assert.assertEquals(actu, exp);
		}
	@Test
	public void logover() {
		boolean logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]/g/path[2]")).isDisplayed();
		Assert.assertTrue(logo);
		
	}

}
