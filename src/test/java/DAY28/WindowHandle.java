package DAY28;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WindowHandle {
    static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10));

        driver.get("https://www.w3schools.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[@class='user-anonymous tnb-certificates-btn tnb-right-side-btn w3-bar-item w3-button w3-right w3-white ga-top ga-top-certificates']")).click();


        Set<String> window_ids = driver.getWindowHandles();

        // approach 1 if we have to navigate to 2-3 websites

        List<String> window_list = new ArrayList(window_ids);

        String parent = window_list.get(0);
        String child = window_list.get(1);

        // still driver is focusing on main window
        // switching to child
        driver.switchTo().window(child);
        System.out.println(driver.getTitle());

        // switching to parent
        driver.switchTo().window(parent);
        System.out.println(driver.getTitle());

        driver.quit();

    }
}
