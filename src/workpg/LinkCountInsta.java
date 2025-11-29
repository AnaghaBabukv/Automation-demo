package workpg;


import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCountInsta {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		driver.manage().window().maximize();
	}
	@Test
	public void linkcount() {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int link=li.size();
		System.out.println("total no of link in the account= "+link);
		for(WebElement temp:li)
		{
			String linkcount=temp.getAttribute("href");
			String linktext=temp.getText();
			System.out.println(linkcount+"-----------"+linktext);
		}
		
	}
}
