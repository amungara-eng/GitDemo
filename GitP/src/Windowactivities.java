import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowactivities {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://google.com");
	      driver.manage().window().maximize();
	      driver.get("https://google.com");
	      driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
          driver.navigate().back();
          driver.navigate().forward();
	}

}
