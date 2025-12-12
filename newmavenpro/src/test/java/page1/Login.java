package page1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	WebDriver driver;
	
	 public void driver(WebDriver driver4) {
			
			this.driver=driver4;
			PageFactory.initElements(driver, this);

}
	 
	 @FindBy(name="username")
	 WebElement UNAME;
	 
	 @FindBy(name="password")
	 WebElement PASWD;
	 
	 @FindBy(xpath="//button[text()=' Login ']")
	 WebElement LOGIN;
	 
	 public void user_enters_username_as_and_password_as(String uname, String paswd) {
		 UNAME.sendKeys(uname);
		 PASWD.sendKeys(paswd);
		 LOGIN.click();
		   
		}
	 
	 public void user_opens_url(String URL) {
			driver.get(URL);
		   
		}
	 
}
