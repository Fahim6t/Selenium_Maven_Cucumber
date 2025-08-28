package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.LoginOrgHRM;

public class RunLoginHRM {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = null; 
		driver = new ChromeDriver();
		
		Thread.sleep(4000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		LoginOrgHRM d = new LoginOrgHRM(driver);
		Thread.sleep(4000);
		d.enterUsername("fahim6t");
		d.enterPassword("1234");
		

		
		
		
	}
}
