package step1;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ReportingUtil.Reporters;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step1_defination {
	
	WebDriver driver=hooks.driver;
	
	Reporters R1;
	
	
	
	@When("User opens URL {string}")
	public void user_opens_url(String URL) throws Throwable, IOException {
		driver.get(URL);
		
		R1=new Reporters();
		R1.CreateHTMLReport("jobs");
		R1.logger(driver, "opening chrome browser", "launching chrome browser");
	}
	
	@When("User enters username as {string} and password as {string}")
	public void user_enters_username_as_and_password_as(String uname, String paswd) throws Throwable, IOException {
		driver.findElement(By.name("username")).sendKeys(uname);
		driver.findElement(By.name("password")).sendKeys(paswd);
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		
		R1.logger(driver, "entering login credentials", "entered login details");
		
	}
	
	@Then("Navigate to jobs Page")
	public void navigate_to_jobs_page() throws Throwable, IOException {
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		driver.findElement(By.xpath("//span[text()='Job ']")).click();
		driver.findElement(By.xpath("//a[text()='Job Titles']")).click();
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		
		R1.logger(driver, "job pabe", "before entering job details");
	}
	
	@When("Add jobs Records with SNAME as {string} SDESCRP as {string} SNOTE as {string}")
	public void add_jobs_records_with_sname_as_sdescrp_as_snote_as(String sname, String sdescrp, String snote) throws Throwable, IOException {
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(sname);
		driver.findElement(By.xpath("//textarea[@placeholder='Type description here']")).sendKeys(sdescrp);
		driver.findElement(By.xpath("//textarea[@placeholder='Add note']")).sendKeys(snote);
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		
		R1.logger(driver, "job details", "After entering job details");
	}
	
	@When("Click on logout button")
	public void click_on_logout_button() {
	  // Welcome
		//Logout
		
		R1.closeReport();
	}
	
	


}
