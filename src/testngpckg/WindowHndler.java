package testngpckg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHndler {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");

	}
	@Test
	public void windowhande() {
		String parentwindow=driver.getWindowHandle();
		System.out.println("parent window title"+driver.getTitle());
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();
		 Set<String> allwindows=driver.getWindowHandles();
		 for(String handle:allwindows)
		 {
			 if(!handle.equalsIgnoreCase(parentwindow))
			 {
				 driver.switchTo().window(handle);
				 driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abcdef");
				 driver.close();
			 }
			 driver.switchTo().window(parentwindow);
		 }
		 
		
	}

}
