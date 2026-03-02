import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Miscellaneous {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
    
		System.setProperty("webdriver.chrome.driver", "C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		//if any session expired ones are coming in between running the script then follow this
	//	driver.manage().deleteCookieNamed("sessionkey");
		//click on any link and login page
		driver.get("https://google.com");
		//take screenshot with below step
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//stores in local
		FileUtils.copyFile(src,new File("C:\\Home-Drive\\Anupama\\screenshot.png"));
		
		
	}

}
