import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HandlingDropdowns
{
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");


        WebElement dropdown = driver.findElement(By.xpath("//select[@id=\"country\"]"));
        Select dropdownEle = new Select(dropdown);
//        dropdownEle.selectByIndex(3);     //by index
//        dropdownEle.selectByValue("france");        //by value of value attribute (starts from lower cases mostly)
        dropdownEle.selectByVisibleText("Japan");  // the text which is visible on UI and is ini text format (starts from upper cases mostly)

        //for capturing all the locations from the dropdown we use Options
        List<WebElement> WebEleOptions = dropdownEle.getOptions();
        System.out.println("Print the number of web Element/ options: "+WebEleOptions.size());  // will give no of options

        //printing the options
        for(int i=0 ; i<WebEleOptions.size();i++)
        {
            System.out.println(WebEleOptions.get(i).getText() ); // prints all the text/options in console
        }



    }
}
