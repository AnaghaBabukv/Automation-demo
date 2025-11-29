package junitpkg;



import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoVerification {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.rediff.com/");
		}
	@Test
	public void logopresent() {
		WebElement logo=driver.findElement(By.xpath("html[1]/body[1]/div[1]/div[1]/div[2]/a[1]/img"));
		
		if(logo.isDisplayed())
		{
			System.out.println("logo is displayed");
		}
		else
		{
			System.out.println("logo is not displayed");
		}
		driver.close();
		}


}
