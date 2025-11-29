package junitpkg;



import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponscodeDcbook {
	ChromeDriver driver;
	@Before
	public void setup() {
		 driver=new ChromeDriver();
		driver.get("https://dcbookstore.com/users/login");
	}
	
	@Test
	public void response() throws Exception {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();
//		System.out.println(linkcount);
		for(WebElement temp:li)
		{
		
			String link=temp.getAttribute("href");
//			String linktext=temp.getText();
//			System.out.println(link+"------"+linktext);
		verifyRC(link);
		}
}

private void verifyRC(String link) throws  Exception {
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
		
	
		
		
	

	
		
	


