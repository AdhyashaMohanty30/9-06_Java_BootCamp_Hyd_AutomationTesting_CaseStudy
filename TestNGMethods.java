package LocatorsTestDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGMethods {

    WebDriver driver;
    String url = "https://practicetestautomation.com/practice-test-login/";

    @BeforeTest
    public void Setup() {
        driver = new ChromeDriver();
        driver.navigate().to(url);
        driver.manage().window().maximize();
    }

    @Test
    public void LocatorsTest() throws InterruptedException {

        driver.findElement(By.name("username")).sendKeys("student");
        driver.findElement(By.name("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();

        Thread.sleep(2000);

      
        String actualText = driver.findElement(
                By.xpath("//h1[@class='post-title']")
        ).getText();

        if(actualText.equals("Logged In Successfully")) {
            System.out.println("Test Case Passed");
        } else {
            System.out.println("Test Case Failed");
        }
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}