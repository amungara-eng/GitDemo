import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators2 {

	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name = "Rahul";
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	      String password = getpassword(driver);
	      driver.get("https://rahulshettyacademy.com/locatorspractice/");
	      driver.findElement(By.id("inputUsername")).sendKeys("Rahul");
	      driver.findElement(By.name("inputPassword")).sendKeys(password);
	      driver.findElement(By.className("signInBtn")).click();
	      Thread.sleep(2000);
	      System.out.println(driver.findElement(By.tagName("p")).getText());
	      Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
	      Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello " + name + ",");
          driver.findElement(By.xpath("//*[text()='Log Out']")).click();
          driver.close();
	}
     public static String getpassword(WebDriver driver) throws InterruptedException
     {
    	 driver.get("https://rahulshettyacademy.com/locatorspractice/");
    	 driver.findElement(By.linkText("Forgot your password?")).click();
    	 Thread.sleep(1000);
    	 driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
	     String passwordtext = driver.findElement(By.cssSelector("form p")).getText();
	     //Please use temporary password 'rahulshettyacademy' to Login.
	     String[] passwordArray = passwordtext.split(" ' ");
	//     String[] passwordArray2 = passwordArray[1].split(" ' ");
	//     passwordArray2[0]; instead of these two lines, we can use the below one by giving 0th index
	     String password = passwordArray[1].split(" ' ")[0];
	     return password;
	     
	     //0th Index - Please use temporary password
	     //1st Index - rahulshettyacademy' to Login.
	     
	     //0th Index - rahulshettyacademy
	     //1st Index - to login
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     
     }
}
