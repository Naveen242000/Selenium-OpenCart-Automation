package basic;

import org.openqa.selenium.By;

public class LoginUser extends BaseClass {

    public void loginUser() throws InterruptedException {
        driver.findElement(By.partialLinkText("Account")).click();
        driver.findElement(By.partialLinkText("Login")).click();
        // Login flow
        driver.findElement(By.id("input-email")).sendKeys("Naveen.yadav2403@gmail.com");;
        driver.findElement(By.id("input-password")).sendKeys("987456123");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        System.out.println("Login Successful!");
        Thread.sleep(2000);
    }
}
