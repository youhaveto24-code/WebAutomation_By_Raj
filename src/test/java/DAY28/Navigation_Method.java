package DAY28;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation_Method {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.apple.com");

        driver.navigate().to("https://www.apple.com/store");

        // come back
        driver.navigate().back();
        System.out.println("Base URL " + driver.getCurrentUrl());

        // go further

        driver.navigate().forward();
        System.out.println("navigated URL " + driver.getCurrentUrl());

        driver.quit();
    }
}
