package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginemptytest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        // Click login without entering anything
        driver.findElement(By.id("login-button")).click();

        // Verify error
        String errorText = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        if(errorText.contains("Username is required")) {
            System.out.println("✅ Empty Field Test PASSED");
        } else {
            System.out.println("❌ Empty Field Test FAILED");
        }
    }
}
