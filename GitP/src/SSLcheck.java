import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class SSLcheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		//block pop ups
		Proxy proxy = new Proxy();
		proxy.setHttpProxy("ipaddress:3337");
		options.setCapability("proxy", proxy);
		//download directory
		Map<String, Object> prefs = new HashMap<String, Object>();
		
		prefs.put("download.default_directory", "/directory/path");
		options.setExperimentalOption("prefs", prefs);
	//	FirefoxOptions options1 = new FirefoxOptions();
	//	options1.setAcceptInsecureCerts(true);
	//	EdgeOptions options2 = new EdgeOptions();
	//	options2.setAcceptInsecureCerts(true);
		System.setProperty("webdriver.chrome.driver", "C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(options);
	//	System.setProperty("webdriver.gecko.driver","C:\\Home-Drive\\Anupama\\geckodriver.exe");
    //    WebDriver driver = new FirefoxDriver(options1);
	//	System.setProperty("webdriver.gecko.driver","C:\\Home-Drive\\Anupama\\Edgedriver\\msedgedriver.exe");
	//     WebDriver driver = new EdgeDriver(options2);
			
		
        driver.get("https://expired.badssl.com/");
        System.out.println(driver.getTitle());
        
	}

}
