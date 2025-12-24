package com.stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario) {
    	
    	if (driver.getPageSource().contains("Welcome") || driver.getPageSource().contains("Logout")) {
    	 scenario.log("✅ Success: User logged in successfully!"); 
    	} else { 
    	scenario.log("❌ Failure: Login was not successful!"); 
    	} 
    	

        try {
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, scenario.getName());
            File screenshotFile = new File(screenshotPath);

            // ✅ Read file into byte array
            byte[] screenshotBytes = Files.readAllBytes(screenshotFile.toPath());

            // ✅ Attach bytes, not File
            scenario.attach(screenshotBytes, "image/png", scenario.getName());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}