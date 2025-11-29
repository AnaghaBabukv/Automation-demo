package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Redifpg {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void verify() {
	boolean b=driver.findElement(By.xpath("//*[contains(@method,'post')]/div/div[9]/div/label[1]/input")).isSelected();
		if(b)
		{
			System.out.println("gender is selected");
		}
		else
		{
			System.out.println("not selected");
		}

	}

}
