package testngpckg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngDemo {
	@BeforeTest
	public void setUp() {
		System.out.println("Browser opening");
	}
	@BeforeMethod
	public void urlLoading() {
		System.out.println("Open url");
	}
	@Test(priority = -2 , groups = "smoke")
	public void test1() {
		System.out.println("Test 1");
		}
	@Test(priority = 3 , invocationCount = 4)
	public void test2() {
		System.out.println("Test 2");
	}
	@Test(priority = 1 , enabled = true)
	public void test3() {
		System.out.println("Test 3");
	}
	@Test(priority = 2 )
	public void test4() {
		System.out.println("Test 4");
	}
	@Test(priority = 4, groups =  "Smoke")
	public void test5() {
		System.out.println("Test 5");
	}
	@AfterMethod
	public void after() {
		System.out.println("repor of test");
	}
	@AfterTest
	public void close() {
		System.out.println("Close browser");
	}

}
