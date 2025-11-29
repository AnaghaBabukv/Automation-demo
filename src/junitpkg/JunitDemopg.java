package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemopg {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void titleverivication() {
		String ExpResult="Google";
		String ActualResult=driver.getTitle();
		if(ExpResult.equalsIgnoreCase(ActualResult))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("failed");
		}
		driver.close();
		
		
	}

}
