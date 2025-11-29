package testngpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DragAndDroppg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
	}
	@Test
	public void dragAndDrop() {
		WebElement bank=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
	WebElement money= driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
	WebElement sale=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
	WebElement moneyt=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
	WebElement bankp=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
	WebElement moneyp=driver.findElement(By.xpath("//*[@id=\"amt7\"]"));
	WebElement salep=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
	WebElement moneytp=driver.findElement(By.xpath("//*[@id=\"amt8\"]"));
	Actions act=new Actions(driver);
	act.dragAndDrop(bank, bankp);
	act.dragAndDrop(money, moneyp);
	act.dragAndDrop(sale, salep);
	act.dragAndDrop(moneyt, moneytp);
	act.perform();
	WebElement button=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
	System.out.println(button.getText());
	


	}

}

