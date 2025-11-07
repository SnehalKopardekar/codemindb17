package javaPractices;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstSeleniumScript {
	public static void main(String[] args) {
		
   //WebDriver driver = new ChromeDriver();
  // WebDriver driver = new EdgeDriver();
   
    WebDriverManager.edgedriver().setup();
    
    WebDriver driver = new EdgeDriver();
   driver.get("https://www.google.com");
   
   driver.manage().window().maximize();
   driver.manage().window().minimize();
   driver.get("http://www.facebook.com");
   driver.quit();
   
	}

}
