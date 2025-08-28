package pages;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginNG {
  
	WebDriver driver;
	By username = By.name("username");
	By password = By.name("password");
  @Test
  public void enterUsername(String input) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(username).sendKeys(input);
	}
  
  public void enterPassword(String input) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(password).sendKeys(input);
	}
  public LoginNG(WebDriver driver) {
		this.driver = driver;
	}


}
