package testngpckg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterisation {
	@Parameters("v")
	@Test
	public void testMethod(String v) {
		System.out.println("value= "+v);
	}

}
