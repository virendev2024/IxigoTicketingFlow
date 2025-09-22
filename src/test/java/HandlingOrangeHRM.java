import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ByIdOrName;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingOrangeHRM
{
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().window().maximize();

        driver.findElement(By.name("username")).sendKeys("admin");
        driver.findElement(By.name("password")).sendKeys("admin123");

        driver.findElement(By.xpath("//button[text()=' Login ']")).click();
        driver.findElement(By.xpath("//span[text()='PIM']")).click();

        driver.findElement(By.xpath("//label[text()='Sub Unit']/ancestor::div[contains(@class,'oxd-input-group')]//div[@class='oxd-select-text-input']")).click();
        //label[text()='Job Title']/ancestor::div[contains(@class,"oxd-input-group")]//div[@class="oxd-select-text-input"]
//        driver.quit();
        //div[text()='Quality Assurance']



    }
}
