package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffTask {
	ChromeDriver driver;
	@Before 
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
	@Test
	public void  rediffTask() {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();
		
		if(linkcount<=30)
		{
			System.out.println("total no of link are more than 30");
		}
		else
		{
			System.out.println("total no of links are less than 30");
		}
		 String pagesource=driver.getPageSource();
		 if(pagesource.contains("create a rediff account"))
		 {
			 System.out.println("test is not presentpresent");
			 
		 }
		 else
		 {
			 System.out.println("text is  present");
		 }
		
	}

}
