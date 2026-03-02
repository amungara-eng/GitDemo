import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindow {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
        
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://rahulshettyacademy.com/angularpractice/");
	      //Switching window
	      driver.switchTo().newWindow(WindowType.TAB);
	      Set<String> handles = driver.getWindowHandles();
	      Iterator<String> it = handles.iterator();
	      String ParentWindowid = it.next();
	      String ChildWindowid = it.next();
	      driver.switchTo().window(ChildWindowid);
	      driver.get("https://rahulshettyacademy.com/");
	    
	     String coursename =  driver.findElement(By.xpath("//h3[text()='Selenium WebDriver with Java - Basics to Advanced']")).getText();
	     driver.switchTo().window(ParentWindowid);
	     WebElement name = driver.findElement(By.cssSelector("[name='name']"));
	     name.sendKeys(coursename);
	     //Screenshot
	     File file=name.getScreenshotAs(OutputType.FILE);
	     FileUtils.copyFile(file, new File("logo.png"));
	     //Get Height and Width
	     System.out.println(name.getRect().getDimension().getHeight());
	     System.out.println(name.getRect().getDimension().getWidth());
	     
	     
	     
	     
	     
	        
	}

}
