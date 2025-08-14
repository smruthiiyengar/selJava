package com.example; // Match your folder structure

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Login {
    public static void main(String[] args) throws InterruptedException {
        //WebDriverManager.chromedriver().setup();
        //WebDriver driver = new ChromeDriver();

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\smrut\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();

        //open browser and get title
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        System.out.println("Title: " + driver.getTitle());
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"inputUsername\"]")).sendKeys("Smruthi");
        driver.findElement(By.xpath("//*[@name=\"inputPassword\"]")).sendKeys("Test");
        driver.findElement(By.xpath("//*[@id=\"container\"]/div[2]/form/div[2]/a")).click();
        driver.findElement(By.xpath("//*[@placeholder=\"Name\"]")).sendKeys("Smruthi");
        driver.findElement(By.xpath("//*[@placeholder=\"Email\"]")).sendKeys("smruthim4@gmail.com");
        driver.findElement(By.xpath("//*[@placeholder=\"Phone Number\"]")).sendKeys("12345678");
        driver.findElement(By.xpath("//*[@id=\"container\"]/div[1]/form/div/button[2]")).click();
        Thread.sleep(3000);

        driver.quit();
    }
}