

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
       
		System.setProperty("webdriver.chrome.driver", "C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//broken url
		//Step 1 get all URL's tied up to the links using Selenium
		//java will call URL's and get the status code
		//if status code is >400 then that url is not working-> link which tied to url is broken
		//a[href*='soap']
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement> links = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		SoftAssert a = new SoftAssert();
		
		for(WebElement link : links)
		{
			String url = link.getAttribute("href");
			HttpURLConnection  conn  =  (HttpURLConnection)new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int rescode = conn.getResponseCode();
			System.out.println(rescode);
			a.assertTrue(rescode<400, "The link with Text"+link.getText()+"is broken with code"+rescode);
			
		}
		
		a.assertAll();
		
		
		
		
		
		
		
		
	}

}
