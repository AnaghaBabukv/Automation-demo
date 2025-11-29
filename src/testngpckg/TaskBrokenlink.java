package testngpckg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TaskBrokenlink {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://santamonicaedu.in/");
	}
	@Test
	public void brokenlink() throws Exception {
		List<WebElement>li=driver.findElements(By.tagName("a"));
		System.out.println("total number of link present"+li.size());
		for(WebElement temp:li)
		{
			String link=temp.getAttribute("href");
			verifyRC(link);
			
		}
	}
	private void verifyRC(String link) throws Exception {
		
		URI ob=new URI(link);
		 HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int responsecode=con.getResponseCode();
		System.out.println(responsecode);
		if(responsecode==404)
		{
			System.out.println(link+"--------broken link--------");
		
		}	
	
		else
		{
			System.out.println(link+"-------Other link");
		}
		
		
	}

}
