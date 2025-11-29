package basic;

import org.openqa.selenium.By;

public class RegisterUser extends BaseClass{
	 public static void main(String[] args) throws InterruptedException {
	        RegisterUser obj = new RegisterUser();
	        obj.start();
	        obj.driver.findElement(By.partialLinkText("Account")).click();
	        obj.driver.findElement(By.partialLinkText("Register")).click();
	        obj.driver.findElement(By.id("input-firstname")).sendKeys("Naveen");
	        obj.driver.findElement(By.id("input-lastname")).sendKeys("Yadav");
	        obj.driver.findElement(By.id("input-email")).sendKeys("Naveen.yadav2403@gmail.com");
	        obj.driver.findElement(By.id("input-telephone")).sendKeys("7080342240");
	        obj.driver.findElement(By.id("input-password")).sendKeys("987456123");
	        obj.driver.findElement(By.id("input-confirm")).sendKeys("987456123");
	        obj.driver.findElement(By.name("agree")).click();
	        obj.driver.findElement(By.cssSelector("input[type='submit']")).click();
	 }
}