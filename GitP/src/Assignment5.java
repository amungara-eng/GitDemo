import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://the-internet.herokuapp.com/");
	      driver.findElement(By.cssSelector("a[href='/nested_frames']")).click();
	      System.out.println(driver.findElements(By.tagName("frame")).size());
	      driver.switchTo().frame("frame-top");
          driver.switchTo().frame("frame-middle");
	      System.out.println(driver.findElement(By.id("content")).getText());
	     

	}

}
