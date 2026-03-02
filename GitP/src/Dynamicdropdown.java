import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamicdropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	      //x path for chennai //a[@value='MAA'] Selenium will select first top left chennai from list. (//a[@value='MAA'])[2]
	      
	      //XPATH FOR BENGALURU //a[@value='BLR']
          driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
          driver.findElement(By.xpath("//a[@value='BLR']")).click();
          Thread.sleep(2000);
          //driver.findElement(By.xpath(("(//a[@value='MAA'])[2]"))).click();
          //Below is how to handle parent and child instead of indexes
          //div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']
          driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
          driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
         
          
	}

}
