package junitpkg;



import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class KeralaPrprtyTask {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
		@Test
		public void login() {
			WebElement username=driver.findElement(By.xpath("//*[contains(@id,'ulogin')]"));
			username.sendKeys("babupp960@gmail.com");
			WebElement password=driver.findElement(By.xpath("//*[contains(@id,'pass')]"));
			password.sendKeys("1111");
			WebElement button=driver.findElement(By.xpath("//*[contains(@type,'button')]"));
			button.click();
			
			
			String url=driver.getCurrentUrl();
			String logurl="https://keralaproperty.in/member/myhome/";
			if(url.equals(logurl))
			{
				System.out.println("error");
			}
			else
			{
				System.out.println("successfully login");
			}

			String actualresult=driver.getTitle();
			System.out.println(actualresult);
		
			WebElement logo= driver.findElement(By.xpath("html[1]/body/header/div[2]/div/a[1]/img"));
			if(logo.isDisplayed())
			{
				System.out.println("logo is presented");
			}
			else
			{
				System.out.println("logo is not presented");
			}
			WebElement drop=driver.findElement(By.xpath("//*[contains(@data-toggle,'dropdown')]"));
			drop.click();
			Select dropdown=new Select(drop);
			dropdown.selectByVisibleText("Ernakulam");
			
			 
			
			
			
			
			
		
		
		
	
	}
}
