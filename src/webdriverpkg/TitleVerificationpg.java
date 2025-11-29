package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerificationpg {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/?zx=1761037940346&no_sw_cr=1");
		String actualresult=driver.getTitle();
		driver.manage().window().maximize();
		String expresult="google";
		System.out.println(actualresult);
		
		if(expresult.equalsIgnoreCase(expresult))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}

	}

}
