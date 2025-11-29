package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertprbm {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/USER/Desktop/alertpg.html");
	}
	@Test
	public void test() {
		WebElement displaybutton=driver.findElement(By.xpath("html/body/input[1]"));
		displaybutton.click();
		Alert a=driver.switchTo().alert();
		String alerttext=a.getText();
		System.out.println(alerttext);
		a.accept();
		driver.findElement(By.xpath("html/body/input[2]")).sendKeys("anagha");
		driver.findElement(By.xpath("html/body/input[3]")).sendKeys("babu");
		
	}

}
