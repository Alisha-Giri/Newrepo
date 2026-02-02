package  QA_Class.NewMaven;
import org.openqa.selenium.chrome.*; 
import org.openqa.selenium.*; 

public class Alerthandling {
	public static void main(String[]  args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		WebElement simplealert_nav, simplealert_button, confirm_alert_nav, confirm_alert_button, prompt_alert_nav, prompt_alert_button;
		    
		simplealert_nav = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a"));
		simplealert_nav.click();
		
		simplealert_button= driver.findElement(By.xpath("//[@id=\"OKTab\"]/button"))
		simplealert_button.click();    
		
		Thread.sleep(2000);
		
		Alert mainalert=driver.switchTo().alert)();
		mainalert.accept();
		
		confirm_alert_nav= driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));     
		confirm_alert_nav.click();    
		
		confirm_alert_button= driver.findElement(By.xpath("//[@id=\"CancelTab\"]/button"));     
		confirm_alert_button.click();     
		
		Thread.sleep(2000);     
		
		mainalert.dismiss();          
		
		prompt_alert_nav=driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a"));     
		prompt_alert_nav.click();     
		
		prompt_alert_button=driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button"));     
		prompt_alert_button.click();     
		
		Thread.sleep(2000);     
		
		mainalert.sendKeys("Class 11");     
		
		mainalert.accept();                     
		    } 
	}
