package workpg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCodeInsta {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
	driver.get("https://www.instagram.com/");
		
//		driver.manage().window().maximize();
	}
	@Test
	public void response() throws Exception  {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		for(WebElement temp:li)
		{
			String link=temp.getAttribute("href");
			verifyRc(link);
		}
	}
	private void verifyRc(String link) throws Exception   {
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int response=con.getResponseCode();
		System.out.println(response);
		if(response==200)
		{
			System.out.println(link+"------successfull link");
		}
		else if(response==404)
		{
			System.out.println(link+"-------is a broken link");
		}
		else
		{
			System.out.println(link+"--------broken link");
		}
		
		
	}

	
}
