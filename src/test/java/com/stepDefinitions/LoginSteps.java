package com.stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;

import static org.junit.Assert.assertTrue;
//import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {
	
    WebDriver driver = Hooks.driver;   

    @Given("user is on the login page")
    public void user_is_on_the_login_page() {
    	   driver.get("https://omrbranch.com/");
    }
    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
    	 driver.findElement(By.id("email")).sendKeys("msugan.be@gmail.com");
         driver.findElement(By.id("pass")).sendKeys("Sugi@007");
     }
    @When("clicks on the login button")
    public void clicks_on_the_login_button() {
    	 driver.findElement(By.xpath("//button[text()='Login']")).click();
    }
    @Then("user should be navigated to the dashboard successfully")
    public void user_should_be_navigated_to_the_dashboard_successfully() throws InterruptedException {
    	
    	Thread.sleep(10000);
    	boolean isLoggedIn = driver.getPageSource().contains("Welcome") 
                || driver.getPageSource().contains("Logout");


assertTrue("Login was not successful!",isLoggedIn);
}
}




    
    
    
    
    
    

