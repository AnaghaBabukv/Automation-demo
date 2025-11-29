package workpg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Tilttlepg {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		String actualresult=driver.getTitle();
		String expectedresult="google";
		System.out.println(actualresult);
		if(expectedresult.equalsIgnoreCase(actualresult))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}

	}

}
