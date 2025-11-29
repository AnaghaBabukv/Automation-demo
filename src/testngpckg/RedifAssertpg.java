package testngpckg;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RedifAssertpg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void button() {
		WebElement checkbutton=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input"));
		String exp="Check availability";
		String act=checkbutton.getAttribute("value");
		
		Assert.assertEquals(act, exp);
		System.out.println("button text verifyed succesfully");
		
	}
	

}
