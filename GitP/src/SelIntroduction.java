import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 //Invoking Browser
        //Chrome - ChromeDriver exten->Methods close get
	      //Firefox - FirefoxDriver ->Methods close
	      //Safari - SafariDriver ->Methods close
	      //WebDriver - Methods
	      // ChromeDriver driver = new ChromeDriver();
	     // chromedriver.exe-> Chrome driver
	     // Selenium manager
		  System.setProperty("webdriver.chrome.driver","C:\\Home-Drive\\Anupama\\Chromedriver\\chromedriver.exe");
	      WebDriver driver = new ChromeDriver();

          //Firefox launch
	       //gecko driver
	       //webdriver.gecko.driver
	     //System.setProperty("webdriver.gecko.driver","C:\\Home-Drive\\Anupama\\geckodriver.exe");
	       
	    // WebDriver driver = new FirefoxDriver();
	      
	   // System.setProperty("webdriver.edge.driver","C:\\Home-Drive\\Anupama\\Edgedriver\\msedgedriver.exe");
	   // WebDriver driver = new EdgeDriver();
	      
	      driver.get("http://www.rahulshettyacademy.com/");
	      
	      System.out.println(driver.getTitle());
	      System.out.println(driver.getCurrentUrl());
	      driver.close();
	     // driver.quit();




	}

}
