package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLinkCount {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/gp/bestsellers/?ref_=nav_cs_bestsellers");
		driver.manage().window().maximize();
	}
	@Test
	public void amzonlink() {
		List<WebElement>Li=driver.findElements(By.tagName("a"));
		int Linkcount=Li.size();
		System.out.println("total no of links presented = "+Linkcount);
		
		for(WebElement temp:Li)
		{
			String link=temp.getAttribute("href");
			String linktext=temp.getText();
			System.out.println(linktext +"--------->"+link);
		}
	}
	

}
