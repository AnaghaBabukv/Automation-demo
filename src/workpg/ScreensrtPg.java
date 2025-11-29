package workpg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScreensrtPg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/USER/Desktop/alertpg.html");
		driver.manage().window().maximize();
	}
	@Test
	public void screensrt() throws IOException {
	File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(c, new File("C:\\Users\\USER\\Desktop\\screenshort2.png"));
	
	WebElement button=driver.findElement(By.xpath("/html/body/input[4]"));
	File buttonimg=button.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(buttonimg, new File("./screenshort2/buttonimg.png"));
	
	}

}
