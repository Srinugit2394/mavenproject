package step1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {
	
static WebDriver driver;

@Before
public void user_launch_chrome_browser() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    System.out.println("hook passed");
}

@Before("@name")
public void test1() {
	 System.out.println("tagged hook passed");
}

@Before("@name or @smoke")
public void test12() {
	 System.out.println("tagged hook22 passed");
}

@After("@name")
public void test2() {
	System.out.println("tagged hook1 passed");
}


@After
public void close_browser() {
	 System.out.println("hook1 passed");
    driver.quit();
}


}

