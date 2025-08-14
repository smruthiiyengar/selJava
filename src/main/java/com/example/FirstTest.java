package com.example; // Match your folder structure

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstTest {
    public static void main(String[] args) throws InterruptedException {
        //WebDriverManager.chromedriver().setup();
        //WebDriver driver = new ChromeDriver();

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\smrut\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();

        //open browser and get title
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        System.out.println("Title: " + driver.getTitle());
        Thread.sleep(5000);
        driver.quit();
    }
}
