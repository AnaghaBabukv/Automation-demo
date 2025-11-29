package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpg {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/USER/Desktop/alertpg.html");
	}
	@Test
	public void alertHandling() {
		WebElement displaybutton=driver.findElement(By.xpath("/html/body/input[1]"));
		displaybutton.click();
		
		Alert a=driver.switchTo().alert();
		String Alerttext=a.getText();
		System.out.println(Alerttext);
		a.accept();
		
	WebElement firstname=driver.findElement(By.xpath("/html/body/input[2]"));
	firstname.sendKeys("Anagha");
		WebElement lastname=driver.findElement(By.xpath("/html/body/input[3]"));
		lastname.sendKeys("Babu");
		
		
	}

}
