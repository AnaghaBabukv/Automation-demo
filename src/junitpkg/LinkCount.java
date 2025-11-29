package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	ChromeDriver driver;
	@Before
 public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void linkCount() {
		List<WebElement> Li=driver.findElements(By.tagName("a"));
		int linkCount=Li.size();
		System.out.println("total no of link present ="+linkCount);
		
		for(WebElement temp:Li)
		{
			String link=temp.getAttribute("href");
			String linktext=temp.getText();
			System.out.println(linktext+"--------->"+link);
			
		}
	}

}