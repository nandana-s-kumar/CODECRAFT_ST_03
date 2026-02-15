package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginnegativetest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("wrong_password");

        driver.findElement(By.id("login-button"))
                .click();

        // Verify error message
        String errorText = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        if(errorText.contains("Username and password do not match")) {
            System.out.println("✅ Negative Test PASSED");
        } else {
            System.out.println("❌ Negative Test FAILED");
        }
    }
}
