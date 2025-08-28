package test;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


import pages.LoginNG;

public class RunNG {
  @Test
  
  public void run() throws InterruptedException, IOException {
//	  FileReader fr = new FileReader("C:\\Users\\fahim.i\\eclipse-drive\\TestNG\\src\\testngdemocollections\\data.properties");
//	  Properties p = new Properties();
//	  p.load(fr);
//	  WebDriver d = new ChromeDriver();
//	  d.get(p.getProperty("url"));
	  
	  
	  WebDriver driver = null; 
		driver = new ChromeDriver();
		FileReader fr = new FileReader("C:\\Users\\fahim.i\\eclipse-mavendemo\\swaglab\\utility\\data.properties");
		Properties p = new Properties();
		p.load(fr);
		
		Thread.sleep(4000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		LoginNG d = new LoginNG(driver);
		Thread.sleep(4000);
		d.enterUsername(p.getProperty("username"));
		d.enterPassword(p.getProperty("password"));
		
		Thread.sleep(3000);
		WebElement submit= driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();
	
  }
  
}
