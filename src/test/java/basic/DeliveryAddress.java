package basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeliveryAddress extends BillingDetails {
    public void fillDelivery() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click continue on delivery address (same as billing)
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("button-payment-address")
        )).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("button-shipping-address")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("button-shipping-method")
        )).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[value='cod']")
        )).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[name='agree']")
        )).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("button-payment-method")
        )).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("button-confirm")
        )).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.partialLinkText("Continue")
        )).click();

        System.out.println("Delivery address confirmed!");
    }
	
}
