import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assignment2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://rahulshettyacademy.com/angularpractice/");
	      Thread.sleep(2000);
	      driver.findElement(By.cssSelector("input[name*='name']")).sendKeys("Rahul");
	      driver.findElement(By.cssSelector("input[name*='email']")).sendKeys("contact@rahulshettyacademy.com");
	      driver.findElement(By.id("exampleInputPassword1")).sendKeys("Rahul");
	      driver.findElement(By.id("exampleCheck1")).click();
	      System.out.println(driver.findElement(By.className("form-check-label")).getText());
	      
	      Select dropdown = new Select(driver.findElement(By.id("exampleFormControlSelect1")));
	       dropdown.selectByIndex(1);
	       driver.findElement(By.cssSelector("input[id*='inlineRadio1']")).click(); 
	       driver.findElement(By.name("bday")).sendKeys("12/24/2025");
	       driver.findElement(By.cssSelector(".btn-success")).click();
	 
	       System.out.println(driver.findElement(By.cssSelector(".alert-success")).getText());
	       
	       
	      
	}

}
