package step;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page1.Home;
import page1.Login;
import page1.Skills;

public class Step_defination {
	
	WebDriver driver;
	
	Login lp;
	Skills sp;
	Home hp;
	
	@Given("User launch chrome browser")
	public void user_launch_chrome_browser() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   
	}
	
	@When("User opens URL {string}")
	public void user_opens_url(String URL) {
		lp=new Login();
		lp.driver(driver);
		lp.user_opens_url(URL);
		
	   
	}
	
	@When("User enters username as {string} and password as {string}")
	public void user_enters_username_as_and_password_as(String uname, String paswd) {
		lp.user_enters_username_as_and_password_as(uname,  paswd);
	   
	}
	
	@Then("Navigate to skills Page")
	public void navigate_to_skills_page() {
		sp=new Skills();
		sp.driver(driver);
		sp.navigate_to_skills_page();
	   
	}
	
	@When("Add skills Records with SNAME as {string} SDESCRP as {string}")
	public void add_skills_records_with_sname_as_sdescrp_as(String sname, String sdescrp) {
		sp.add_skills_records_with_sname_as_sdescrp_as(sname, sdescrp);
	   
	}
	
	@When("Click on logout button")
	public void click_on_logout_button() {
		hp=new Home();
		hp.driver(driver);
		hp.click_on_logout_button();
	    
	}
	
	@Then("Close Browser")
	public void close_browser() {
		hp.close_browser();
	   
	}
	

}
