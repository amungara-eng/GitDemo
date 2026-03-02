import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment7 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     
		System.setProperty("webdriver.chrome.driver", "C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='courses']//tr[position()>1]"));
		int rowCount = rows.size();

		System.out.println("Number of rows: " + rowCount);
		List<WebElement> cells = driver.findElements(By.xpath("//table[@name='courses']//tr[3]//td[2]"));
		for (WebElement cell : cells) {
		    System.out.println(cell.getText());
		}
		
		List<WebElement> columns = driver.findElements(By.xpath("//table[@name='courses']//th"));
		int columnCount = columns.size();

		System.out.println("Number of columns : " + columnCount);
		
		
	}

}
