package basic;



import org.openqa.selenium.By;


public class BillingDetails extends AddProductToCart {

    public void fillBilling() throws InterruptedException {

        driver.findElement(By.id("input-payment-firstname")).sendKeys("Naveen");
        driver.findElement(By.id("input-payment-lastname")).sendKeys("Yadav");
        driver.findElement(By.id("input-payment-company")).sendKeys("infosycs");
        driver.findElement(By.id("input-payment-address-1")).sendKeys("123 Main Street");
        driver.findElement(By.id("input-payment-city")).sendKeys("Delhi");
        driver.findElement(By.id("input-payment-postcode")).sendKeys("110001");
        driver.findElement(By.id("input-payment-country")).sendKeys("India");
        driver.findElement(By.id("input-payment-zone")).sendKeys("Delhi");
        driver.findElement(By.id("button-payment-address")).click();
        System.out.println("Billing details entered successfully!");

        Thread.sleep(2000);
    }

}
