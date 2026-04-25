package by.kufar;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TEST {
    @Test
    public void test(){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.kufar.by/l");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String xpathInputPrin = "//*[@id=\"__next\"]/div[2]/div/div/div/div/button[2]/span";
        WebElement inputPrin = driver.findElement(By.xpath(xpathInputPrin));
        inputPrin.click();
        WebDriverWait waitP = new WebDriverWait(driver, Duration.ofSeconds(10));

        String xpathResultMassage = "//*[@id=\"footer-container\"]/div[2]/div[1]/div[2]/div[1]/div[1]/p";
        WebElement resultMassage = driver.findElement(By.xpath(xpathResultMassage));
        String actualResultMassageText = resultMassage.getText();

        Assertions.assertEquals("О Куфаре", actualResultMassageText);

        driver.quit();
    }
}
