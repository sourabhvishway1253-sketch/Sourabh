package stepDefination;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import javax.xml.xpath.XPath;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginToApplication {
WebDriver driver;
	@Given("enter the url")
	public void enter_the_url() {
	                  driver = new ChromeDriver();
	                 driver.get("http://localhost:8888/");
	                 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	                 
	}
	@When("enter the username {string} and password {string}")
	public void enter_the_username_and_password(String Username, String Password)
	{
		driver.findElement(By.name("user_name")).sendKeys(Username);
		driver.findElement(By.name("user_password")).sendKeys(Password);
		

	}
	@Then("click on login button")
	public void click_on_login_button() {
	    driver.findElement(By.id("submitButton")).click();
	}
	@Then("The home page should be displayed")
	public void the_home_page_should_be_displayed() {
	        @Nullable
			String actTitle = driver.getTitle();
	        
	        if (actTitle.contains("Home"))
	        {
				System.out.println("The Homepage Should be Displayed");
			} 
	        else 
	        {
                System.out.println("The Homepage Should not be  Displayed");
			}
	}
	
	@Then("error message should be displayed")
	public void error_message_should_be_displayed() {
	   String expError = driver.findElement(By.xpath("//div[contains(text(),\"You must specify a valid username and password.\")]")).getText();
	   
	   if (expError.contains("You must specify a valid username and password.")) 

	   {
		   System.out.println("error message is displayed");
	    }
	   else {
		   System.out.println("error message is not displayed");
	}
	}

	@When("^enter the username (.+) and Password (.+)$")
	public void enter_the_username_admin_and_password_admin(String Username, String Password ) {
		driver.findElement(By.name("user_name")).sendKeys(Username);
		driver.findElement(By.name("user_password")).sendKeys(Password);
	}
	@Then("Home page should be displayed")
	public void home_page_should_be_displayed() {
		String actTitle = driver.getTitle();
        
        if (actTitle.contains("Home"))
        {
			System.out.println("The Homepage Should be Displayed");
		} 
        else 
        {
            System.out.println("The Homepage Should not be  Displayed");
		}
	}

	@When("enter the username and password and click on login button")
	public void enter_the_username_and_password_and_click_on_login_button(io.cucumber.datatable.DataTable dataTable) {
		                       List<List<String>> data = dataTable.asLists();
		                       String USERNAME = data.get(0).get(0);
		                       String PASSWORD = data.get(0).get(1);
		                       
		                       driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		               		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		               	   driver.findElement(By.id("submitButton")).click();
	}
}
