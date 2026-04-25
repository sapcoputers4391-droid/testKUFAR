package by.kufar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestKufar {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.kufar.by/l");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String xpathInputPrin = "//*[@id=\"__next\"]/div[2]/div/div/div/div/button[2]/span";
        WebElement inputPrin = driver.findElement(By.xpath(xpathInputPrin));
        inputPrin.click();
        WebDriverWait waitP = new WebDriverWait(driver, Duration.ofSeconds(10));

        String xpathResultMassage = "//*[@id=\"main-content\"]/div[5]/div/div[1]/div[1]/div[1]/div[1]/div/div[2]/a[1]/span";
        WebElement resultMassage = driver.findElement(By.xpath(xpathResultMassage));
        String actualResultMassageText = resultMassage.getText();

        System.out.println(actualResultMassageText);


    }
}
