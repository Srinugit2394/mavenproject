package page1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Skills {
	
	WebDriver driver;
	
	 public void driver(WebDriver driver4) {
			
			this.driver=driver4;
			PageFactory.initElements(driver, this);
			
	 }
	 
	 @FindBy(xpath="//span[text()='Admin']")
	 WebElement ADMIN;
	 
	 @FindBy(xpath="//span[text()='Qualifications ']")
	 WebElement SKILLS;
	 
	 @FindBy(xpath="//a[text()='Skills']")
	 WebElement SPAGE;
	 
	 @FindBy(xpath="//button[text()=' Add ']")
	 WebElement ADD;
	 
	 @FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	 WebElement SNAME;
	 
	 @FindBy(xpath="//textarea[@placeholder='Type description here']")
	 WebElement SDECP;
	 
	 @FindBy(xpath="//button[text()=' Save ']")
	 WebElement SAVE;
	 
	 
	 
	 public void navigate_to_skills_page() {
		 ADMIN.click();
		 SKILLS.click();
		 SPAGE.click();
		 ADD.click();
		   
		}
	 
	 public void add_skills_records_with_sname_as_sdescrp_as(String sname, String sdescrp) {
		 SNAME.sendKeys(sname);
		 SDECP.sendKeys(sdescrp);
		 SAVE.click();
		   
		}

}
