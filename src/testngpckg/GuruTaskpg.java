package testngpckg;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GuruTaskpg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
	@Test
	public void click() {
		
		WebElement rightclick=driver.findElement(By.xpath("html[1]/body/span"));
		WebElement doubleclick=driver.findElement(By.xpath("html[1]/body/button"));
	WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]"));
		Actions act=new Actions(driver);
		act.contextClick(rightclick).perform();
		edit.click();
		driver.switchTo().alert().accept();
		act.doubleClick(doubleclick).perform();
		Alert a=driver.switchTo().alert();
		String alerttext=a.getText();
		System.out.println(alerttext);
		
		

	
		
		
		
		
		
	}

}
