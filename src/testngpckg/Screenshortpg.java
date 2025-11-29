package testngpckg;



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

public class Screenshortpg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/USER/Desktop/alertpg.html");
		driver.manage().window().maximize();
	}
	@Test
	public void screenshort() throws IOException {
		File c= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("C:\\Users\\USER\\Desktop\\screenshortpg.png"));
		
WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
	File buttonImg=button.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(buttonImg, new File("./screenshortp/buttonmimg.png"));
	}
	

}
