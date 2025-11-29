package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class PagrSourcepg {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/?zx=1761037940346&no_sw_cr=1");
		driver.manage().window().maximize();
		String pagesource=driver.getPageSource();
		
		if(pagesource.contains("Gmail"))
		{
			System.out.println("test present");
		}
		else
		{
			System.out.println("test not present");
		}
		
		
		

	}

}
