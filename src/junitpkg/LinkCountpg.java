package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCountpg {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void linkcount() {
		List<WebElement>li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();
		System.out.println("total no of link presented = "+linkcount);
		for(WebElement temp:li)
		{
			String link=temp.getAttribute("href");
			String linktext =temp.getText();
			System.out.println(link+"---------"+linktext);
		}
	}

}
