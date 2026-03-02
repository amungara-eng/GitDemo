import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Locators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// implicit wait - 5 seconds 
     
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\Chromedriver\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	      driver.get("https://rahulshettyacademy.com/locatorspractice/");
	      driver.findElement(By.id("inputUsername")).sendKeys("Rahul");
	      driver.findElement(By.name("inputPassword")).sendKeys("welcome");
	      driver.findElement(By.className("signInBtn")).click();
	      //Thread.sleep(1000); //We can use this syntax when one browser had different views 
	      System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
	      driver.findElement(By.linkText("Forgot your password?")).click();
	      driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
	      driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("rahul@gmail.com");
	      driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
	      driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("andrew@gmail.com");
	      driver.findElement(By.xpath("//form/input[3]")).sendKeys("9848012345");
	      driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
	      System.out.println(driver.findElement(By.cssSelector("form p")).getText());
	      driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
	      try {
	    	    Thread.sleep(2000); // wait 2 seconds
	    	} catch (InterruptedException e) {
	    	    e.printStackTrace();
	    	}
	      driver.findElement(By.cssSelector("#inputUsername")).sendKeys("Rahul");
	      driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
	      driver.findElement(By.id("chkboxOne")).click();
	      driver.findElement(By.id("chkboxTwo")).click();
	     // driver.findElement(By.xpath("//button[contains(@class,'submit']")).click();
	      driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	      
	 
	}

}
