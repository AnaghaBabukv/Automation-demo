package workpg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class KeralaprprtyPg {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
	}
	@Test
	//total link count
	public void login() throws Exception  {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("total link present in the  page: "+li.size());
		for(WebElement temp:li)
		{
		String linkcount=temp.getAttribute("href");
		System.out.println(linkcount);
		}
		
		
		//login
		driver.findElement(By.xpath("html[1]/body/header/div[1]/div/a")).click();
		driver.findElement(By.xpath("//*[contains(@id,'ulogin')]")).sendKeys("babupp960@gmail.com");
		driver.findElement(By.xpath("//*[contains(@id,'upass')]")).sendKeys("1111");
		driver.findElement(By.xpath("//*[contains(@id,'sub_logbtn')]")).click();
		Thread.sleep(2000);
		
		
		
		//get current URL
				String exp="https://keralaproperty.in/member/myhome/";
				String act=driver.getCurrentUrl();
				System.out.println("--------------");
				System.out.println("current url :"+act);
				Thread.sleep(30000);
				if(exp.equals(act))
				{
					System.out.println("successfully login");
				}
				else
				{
					System.out.println("error");
				}
				
				
				//page title
				String title=driver.getTitle();
				System.out.println("page title :"+title);
				
				//logo verification
				WebElement logo=driver.findElement(By.xpath("html[1]/body/header/div[2]/div/a[1]/img"));
				if(logo.isDisplayed())
				{
					System.out.println("logo is displayed");
				}
				else
				{
					System.out.println("logo is not displayed");
				}
				
				//dropdown
				WebElement drop=driver.findElement(By.xpath("//*[contains(@data-toggle,'dropdown')]"));
				drop.click();
				Select dropdown=new Select(drop);
				dropdown.selectByVisibleText("Ernakulam");
				
			}
	@After
	public void close() {
		driver.close();
	}
		
	}
	


