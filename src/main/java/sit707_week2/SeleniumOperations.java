package sit707_week2;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

/**
 * This class demonstrates Selenium locator APIs to identify HTML elements.
 * 
 * Details in Selenium documentation https://www.selenium.dev/documentation/webdriver/elements/locators/
 * 
 * @author Ahsan Habib
 */
public class SeleniumOperations {

	public static void sleep(int sec) {
		try {
			Thread.sleep(sec*1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void officeworks_registration_page(String url) {
		// Step 1: Locate chrome driver folder in the local drive.
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver.exe");
		
		// Step 2: Use above chrome driver to open up a chromium browser.
		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		
		System.out.println("Driver info: " + driver);
		
		sleep(2);
	
		// Load a webpage in chromium browser.
		driver.get(url);
		
		/*
		 * How to identify a HTML input field -
		 * Step 1: Inspect the webpage, 
		 * Step 2: locate the input field, 
		 * Step 3: Find out how to identify it, by id/name/...
		 */
		
		// Find first input field which is firstname
		WebElement element = driver.findElement(By.id("firstname"));
		System.out.println("Found element: " + element);
		// Send first name
		element.sendKeys("Kavisha");
		
		/*
		 * Find following input fields and populate with values
		 */
		WebElement element1 = driver.findElement(By.id("lastname"));
		System.out.println("Found element: " +element1 );
		// Send first name
		element1.sendKeys("Savla");
		
		
		
		WebElement element2 = driver.findElement(By.id("phoneNumber"));
		System.out.println("Found element: " +element2 );
		element2.sendKeys("86432219");
		
		WebElement element3  = driver.findElement(By.id("email"));
		System.out.println("Found element: " +element3 );
		element3.sendKeys("kavisha_savla@email.com");
		
		
		WebElement element4 = driver.findElement(By.id("password"));
		System.out.println("Found element: " +element4  );
		element4.sendKeys("Kavisha@8169");
		
		

		WebElement element5 = driver.findElement(By.id("confirmPassword"));
		System.out.println("Found element: " +element5  );
		element5.sendKeys("Kavisha@8169");
		/*
		 * 
		 * 
		

	  
		 * Identify button 'Create account' and click to submit using Selenium API.
		 */
		 WebElement createButton = driver.findElement(By.xpath("//button[contains(text(),'Create account')]"));
		    createButton.click();
		    
		   
//		WebElement createButton = driver.findElement(By.className("ActionButton__StyledButton-r7njn9-0 iJIqgV"));
//		createButton.click();
//		
		/*
		 * Take screenshot using selenium API.
		 */
		    try {
		        TakesScreenshot ts = (TakesScreenshot) driver;
		        File srcFile = ts.getScreenshotAs(OutputType.FILE);

		        // Define where to save the screenshot
		        File destFile = new File("C:\\Users\\Kavisha\\Desktop\\officeworks_registration.png");

		        // Copy the temporary screenshot to the final location
		        FileHandler.copy(srcFile, destFile);

		        System.out.println("Officeworks screenshot saved successfully!");

		    } catch (IOException e) {
		        e.printStackTrace();
		    }
		
		
		// Sleep a while
		sleep(3);
		
		// close chrome driver
		driver.close();	
	}
	
	public static void second_registration_page(String url) {
	    System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver.exe");
	    WebDriver driver = new ChromeDriver();

	    try {
	        driver.get(url);
	        sleep(3);

	        driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Kavisha");
	        driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Savla");
	        driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Melbourne");
	        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("kavishasavla8169@gmail.com");
	        driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("0447185916");

	        sleep(2); // wait for page rendering

	        // Take screenshot
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File srcFile = ts.getScreenshotAs(OutputType.FILE);
	        File destFile = new File("C:\\Users\\Kavisha\\Desktop\\officeworks_registration.png");
	        FileHandler.copy(srcFile, destFile);

	        System.out.println("Second website screenshot saved successfully!");

	        sleep(2);

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        driver.quit();
	    }
	}	
	
}
