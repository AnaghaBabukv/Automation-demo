package workpg;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitlepg {
	public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.navigate().to("https://www.instagram.com/");
	String actualresult=driver.getTitle();
	String expectedresult="instagram";
	System.out.println(actualresult);
	if(actualresult.equalsIgnoreCase(expectedresult))
	{
		System.out.println("pass");
	}
	else
	{
		System.out.println("fail");
	}
	}
	
	
}
	
	
	


