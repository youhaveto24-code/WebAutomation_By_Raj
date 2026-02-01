package Day26;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdriver_Method {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.orangehrm.com/");

        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        //System.out.println(driver.getPageSource());
        System.out.println("Window id " + driver.getWindowHandle());  // to get the window id , return string and this will be different id every time
        System.out.println(driver.getWindowHandles()); // will return set consisting all windows id

        driver.quit();
    }
}
