import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwagDemo {

	public static void main(String[] args) {
		
	  WebDriver driver=new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  
	  driver.get("https://www.saucedemo.com/");
	  
	  System.out.println(driver.getTitle());
	  
	  WebElement un=driver.findElement(By.xpath("//input[@placeholder='Username']"));
	  un.sendKeys("standard_user");
	  
	  WebElement pwd=driver.findElement(By.xpath("//input[@placeholder='Password']"));
	  pwd.sendKeys("secret_sauce");
	  
	  WebElement lgnbtn=driver.findElement(By.xpath("//input[@type='submit']"));
	  lgnbtn.click();
	  
	  
	  
	  System.out.println("login sucess");
	  driver.close();


	}

}
