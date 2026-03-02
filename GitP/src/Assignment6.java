import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	      driver.findElement(By.xpath("//input[@id='checkBoxOption2']")).click();
	      String labelText = driver.findElement(By.cssSelector("label[for='benz']")).getText();
	      System.out.println(labelText);
	      Select dropdown = new Select(driver.findElement(By.id("dropdown-class-example")));
	      dropdown.selectByVisibleText(labelText);
	      driver.findElement(By.cssSelector("input[id='name']")).sendKeys(labelText);
	      driver.findElement(By.id("alertbtn")).click();
	      String text = driver.switchTo().alert().getText();
	      
	      if(text.contains(labelText))
	      {
	    	  System.out.println("Alert message success");
	      }
	      
	      else
	    	  System.out.println("Alert message is not successful");
	}

}
