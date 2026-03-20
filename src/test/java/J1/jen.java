package J1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class jen {
	ChromeDriver ob;
	@BeforeTest
	public void entering()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ob = new ChromeDriver();
		ob.get("https://www.google.com");
	}
	
	@AfterTest
	public void closing()
	{
		ob.quit();
	}
	
	@BeforeClass
	public void max()
	{
		ob.manage().window().maximize();
	}
	
	@AfterClass
	public void gettingurl()
	{
		System.out.println(ob.getCurrentUrl());
	}
	
	@BeforeMethod
	public void ref()
	{
		ob.navigate().refresh();
	}
	
	@AfterMethod
	public void deleting()
	{
		ob.manage().deleteAllCookies();
	}

	@Test
	public void title()
	{
		System.out.println(ob.getTitle());
	}
	
	@Test
	public void clickingg()
	{
		ob.findElementByLinkText("Gmail").click();
	}
	}
