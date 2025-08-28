package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginOrgHRM {
	WebDriver driver = null;
	
	By username = By.name("username");
	By password = By.name("password");
	
	public void enterUsername(String input) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(username).sendKeys(input);
	}
	
	public void enterPassword(String input) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(password).sendKeys(input);
	}
	
	public LoginOrgHRM(WebDriver driver) {
		this.driver = driver;
	}
	
}
