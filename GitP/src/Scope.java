import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scope {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		//1.give the count of links in the web page
		//2.count of footer section
		System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	      System.out.println(driver.findElements(By.tagName("a")).size());
	      
	      WebElement footerdriver = driver.findElement(By.id("gf-BIG"));//limiting webdriver scope
	      System.out.println(footerdriver.findElements(By.tagName("a")).size());
	      //3. count of first section in the footer
	      WebElement columndriver = footerdriver.findElement(By.xpath("//table/tbody/tr/td/ul[1]"));
	      System.out.println(columndriver.findElements(By.tagName("a")).size());
	      //4. click on each link in the column and check if the pages are opening
	      for(int i=0; i<columndriver.findElements(By.tagName("a")).size();i++)
	      {
	    	  String clickonlinktab=Keys.chord(Keys.CONTROL,Keys.ENTER);
	    	  columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinktab);
	      }
	    	  //navigate to all child windows and capture the title by using set and while loop
	    	  Set<String> abc=driver.getWindowHandles();//5
	    	  Iterator<String> it = abc.iterator();
	    	  
	    	  while(it.hasNext()) //hasnext tells whether it is present or not. it runs till it fails
	    	  {
	    		  driver.switchTo().window(it.next());//condition is next means it presents and move it to next
	    		  System.out.println(driver.getTitle());
	    		  
	    	  }
	    	  
	    	  
	    	  
	    	  
	    	  
	    	  
	    	  
	    	  
	      }
	}


