package junitpkg;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class ResponsCode {
	String link="https://www.facebook.com/";
	@Test
	public void responsecode() throws Exception {
	URI ob=new URI(link);
	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	int responseCode=con.getResponseCode();
	System.out.println(responseCode);
	if(responseCode==200)
	{
		System.out.println(link+"---------is a succesfull link");
	}
	else if (responseCode==404)
	{
		System.out.println("broken link");
	}
	else
	{
		System.out.println("other link");
	}
	}
}
