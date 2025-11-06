package com;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class BaseClass {
    public static WebDriver driver;

    
    	public static void setupBrowser() {
    	    ConfigReader.loadConfig();
    	    String browser = ConfigReader.get("browser");

    	    if (browser.equalsIgnoreCase("chrome")) {
    	        WebDriverManager.chromedriver().setup();
    	        driver = new ChromeDriver();
    	    } else if (browser.equalsIgnoreCase("firefox")) {
    	        WebDriverManager.firefoxdriver().setup();
    	        driver = new FirefoxDriver();
    	    } else if (browser.equalsIgnoreCase("edge")) {
    	        WebDriverManager.edgedriver().setup();
    	        driver = new EdgeDriver();
    	    }

    	    driver.manage().window().maximize();
    	}

    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Screenshot method
    public static String takeScreenshot(String screenshotName) {
        String path = System.getProperty("user.dir") + "/screenshot/" + screenshotName + ".png";
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            File dest = new File(path);
            dest.getParentFile().mkdirs(); // folder create if not exists
            Files.copy(src.toPath(), dest.toPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return path; // final changes
    }
}
