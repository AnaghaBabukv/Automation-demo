package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;

public class Demopg {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();//to open browser
		driver.get("https://www.google.com/?zx=1761037940346&no_sw_cr=1");//to launch/load web application or url
		driver.manage().window().maximize();
		driver.close();//to close current window
		driver.quit();//to close entire browser
	}

}
