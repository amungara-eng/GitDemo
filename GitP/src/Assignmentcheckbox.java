import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignmentcheckbox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	      Thread.sleep(2000);
	      System.out.println(driver.findElement(By.cssSelector("input[id*='checkBoxOption1']")).isSelected());
	      driver.findElement(By.cssSelector("input[id*='checkBoxOption1']")).click();
	      driver.findElement(By.cssSelector("input[id*='checkBoxOption1']")).click();
	      System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
	      //.ui-state-default.ui-state-active

	}

}
