package QA_Class.NewMaven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class FirstDay {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoblaze.com");
		WebElement nav_login, login_username, login_password,login_button;
		nav_login= driver.findElement(By.id("login2"));
		nav_login.click();
		
		login_username=driver.findElement(By.id("loginusername"));
		login_username.sendKeys("testmorning");
		
		login_password=driver.findElement(By.id("loginpassword"));
		login_password.sendKeys("test123");
		
		login_button=driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
		login_button.click();
		Thread.sleep(4000);
		
		driver.quit();

		}
}

	