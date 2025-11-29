package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
    
public class ResponsCodeAllLink {
	ChromeDriver driver;
	@Before
	public void setup() {
		 driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void response() throws Exception {
		List<WebElement> li=driver.findElements(By.tagName("a"));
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
		if(responsecode==200)
		{
			System.out.println(link+"--------succesfull link");
		}
		else if(responsecode==404)
		{
			System.out.println(link+"--------broken link");
		}
		else
		{
			System.out.println("other link");
		}
		
		
	}

		
	

}
