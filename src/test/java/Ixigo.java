import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public class Ixigo {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.ixigo.com/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Handle popup if it appears
        try {
            By closePopup = By.xpath("//div[contains(@class,'close') or @class='ixi-icon-cross']");
            WebElement popupCloseBtn = wait.until(ExpectedConditions.elementToBeClickable(closePopup));
            popupCloseBtn.click();
            System.out.println("Popup closed successfully");
        } catch (TimeoutException e) {
            System.out.println("No popup appeared");
        }

        // Step 2: Click on the 'From' field
        By fromField = By.xpath("//p[@data-testid='originId']//span[text()='From']");
        wait.until(ExpectedConditions.elementToBeClickable(fromField)).click();

        // Step 3: Enter city name in input
        WebElement fromInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='From']")));
        fromInput.sendKeys("New Delhi");

        // Step 4: Select city from dropdown
        String cityName = "New Delhi, Delhi, India";
        By cityOption = By.xpath("//div[contains(text(),'" + cityName + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(cityOption)).click();

        System.out.println("City selected successfully");

        Thread.sleep(3000);
        driver.quit();
    }
}
