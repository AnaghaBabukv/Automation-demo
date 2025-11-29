package testngpckg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadTwo {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
	}
	@Test
	public void fileupld() throws InterruptedException, AWTException {
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).click();
		Thread.sleep(2000);
		fileupload("file:///C:/Users/USER/Downloads/sql%20notesdoc%20%20(2).docx.pdf");
		driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
	}
	private void fileupload(String filepath) throws AWTException {
		StringSelection str=new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		 Robot robo=new Robot();
		 robo.keyPress(KeyEvent.VK_CONTROL);
		 robo.keyPress(KeyEvent.VK_V);
		 robo.keyRelease(KeyEvent.VK_V);
		 robo.keyRelease(KeyEvent.VK_CONTROL);
		 
		 robo.delay(2000);
		 
		
		
	}

}
