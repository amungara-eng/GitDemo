

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionDemo {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Home-Drive\\Anupama\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
     //   driver.get("https://www.amazon.com/");
          
     //   Actions a = new Actions(driver);
     //   WebElement move = driver.findElement(By.id("twotabsearchtextbox"));
       // WebElement move = driver.findElement(By.cssSelector("a[id='nav-link-accountList']"));
       // a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").build().perform();
     //   a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().sendKeys(Keys.SHIFT,"hello").build().perform();
     //   a.moveToElement(move).build().perform();
        driver.get("https://the-internet.herokuapp.com/key_presses");
        WebElement input = driver.findElement(By.id("target"));

        Actions a = new Actions(driver);
        a.click(input).keyDown(Keys.SHIFT).sendKeys("hello").keyUp(Keys.SHIFT).doubleClick().contextClick().perform();
    }
}

