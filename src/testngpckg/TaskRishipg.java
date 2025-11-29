package testngpckg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TaskRishipg {
	ChromeDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
	}
	@Parameters({"email", "password"})
	@Test
	public void login(String email, String password) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.findElement(By.xpath("//*[contains(@title,'My Account')]/i")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@data-content-piece,'sign-in')]"))).click();
		driver.findElement(By.xpath("//*[contains(@data-content-piece,'sign-in')]")).click();
	driver.findElement(By.xpath("//*[@id=\\\"cont-login-with-email\\\"]/form/div[2]/input")).sendKeys(email);
	driver.findElement(By.xpath("//*[contains(@type,'submit')]")).sendKeys(password);
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/button[1]")).click();
	}

}
