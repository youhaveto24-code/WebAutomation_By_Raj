package Day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class Conditional_methods {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.ajio.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // AJIO logo
        boolean logo = wait
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(@class,'logo')]")))
                .isDisplayed();

        System.out.println("Display status of logo: " + logo);

        // AJIO search box
        boolean inputBox = wait
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("searchVal")))
                .isEnabled();

        System.out.println("Input box status: " + inputBox);

        driver.quit();
    }
}
