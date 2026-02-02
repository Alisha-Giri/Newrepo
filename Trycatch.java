package QA_Class.NewMaven;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Trycatch {

		public static void main(String[] args) {
				WebDriver driver = new ChromeDriver();
				WebElement nav_login, login_username, login_password, login_button;
				// TODO Auto-generated method stub
				try {
					try {
						 // to launch the chrome browser
						driver.manage().window().maximize(); // to maximize the window
						driver.get("https://demoblaze.com"); // to launch the url
//						WebElement nav_login, login_username, login_password, login_button;
						nav_login =driver.findElement(By.id("login2"));
						nav_login.click();
//						driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
						login_username=driver.findElement(By.id("loginusername"));
						login_username.sendKeys("testmorning");
						login_password=driver.findElement(By.id("loginpassword"));
						login_password.sendKeys("test123");
						login_button=driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
						login_button.click();
						try {
							Thread.sleep(4000);
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						driver.quit();
					}
					catch (ElementNotInteractableException e) {
						System.out.println("Exception handled: " + e.getMessage());
						driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
						login_username=driver.findElement(By.id("loginusernam"));
						login_username.sendKeys("testmorning");
						login_password=driver.findElement(By.id("loginpassword"));
						login_password.sendKeys("test123");
						login_button=driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
						login_button.click();
						try {
							Thread.sleep(4000);
						} catch (InterruptedException ie) {
							ie.printStackTrace();
						}
						
						driver.quit();
					}
					
				}catch(Exception e) {
					System.out.println("Outer catch block: " + e.getMessage());
				}

		   }
	}


