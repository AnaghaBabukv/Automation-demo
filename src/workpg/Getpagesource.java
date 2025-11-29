package workpg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Getpagesource {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://dcbookstore.com/");
		String pagsrcs=driver.getPageSource();
		if(pagsrcs.contains("DC Top 100"))
		{
			System.out.println("text pass");
		}
		else
		{
			System.out.println("text fail");
		}

	}

}
