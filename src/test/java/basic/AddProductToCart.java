package basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddProductToCart extends LoginUser {

    public void addProductToCart() throws InterruptedException {
    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        driver.findElement(By.cssSelector("input[type='text']")).sendKeys("iphone");
	        driver.findElement(By.cssSelector("span[class='input-group-btn']")).click(); 
	        driver.findElement(By.cssSelector("img[title='iPhone']")).click(); 
	        driver.findElement(By.id("button-cart")).click();
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//span[contains(text(),'Shopping Cart')]")
	            )).click();

	            // Checkout
	            wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Checkout"))).click();
	        Thread.sleep(2000);
	    }
}
