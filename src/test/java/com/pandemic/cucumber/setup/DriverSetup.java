package com.pandemic.cucumber.setup;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverSetup {

	public static WebDriver driver;
	public static ConfigFileReader fileReader = new ConfigFileReader();
	
	public static WebDriver getDriver() {
		
		if (driver == null) {
			String browser = fileReader.getBrowserName();
			
			System.out.println("Launching browser: " + browser);
			
			switch(browser) 
			{
			case "firefox": driver = new FirefoxDriver(); break;
			case "chrome": driver = new ChromeDriver(); break;
			case "edge": driver = new EdgeDriver(); break;
			default: throw new RuntimeException("Unsupported browser: " + browser);
			}
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		}
		return driver;
	}
	
	public static void closeDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Error closing driver: " + e.getMessage());
            } finally {
                driver = null;
            }
        }
    }
}
