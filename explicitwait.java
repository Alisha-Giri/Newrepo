package QA_Class.NewMaven;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class explicitwait {

			public static void main(String[] args) throws InterruptedException {
				// TODO Auto-generated method stub
				WebDriver driver = new ChromeDriver(); // to launch the chrome browser
				
				driver.manage().window().maximize(); // to maximize the window
				
				driver.get("https://demoblaze.com"); // to launch the url
				
				WebElement nav_login, login_username, login_password, login_button;
				
				nav_login =driver.findElement(By.id("login2"));
				nav_login.click();
				
				WebDriverWait ww = new WebDriverWait(driver, Duration.ofSeconds(10));
				
				login_username= ww.until(ExpectedConditions.elementToBeClickable(By.id("loginusername")));
				login_username.sendKeys("testmorning");
				
				login_password=driver.findElement(By.id("loginpassword"));
				login_password.sendKeys("test123");
				
				login_button=driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
				login_button.click();
				
				Thread.sleep(4000);
				
				driver.quit();

			}

		}


