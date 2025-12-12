package page1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Home {
	
	WebDriver driver;
	
	 public void driver(WebDriver driver4) {
			
			this.driver=driver4;
			PageFactory.initElements(driver, this);
			

}
	 
	 public void click_on_logout_button() {
			//Welcome
			//Logout
		    
		}
	 
	 public void close_browser() {
			//driver.quit();
		   
		}
	 
}
