package Day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {
    static void main() {
        WebDriver driver = new  ChromeDriver();
        driver.get("https://www.amazon.in/");

        driver.manage().window().maximize();

        //1 . xpath with single attribute       ex-> //tagname[@attribute='value']

        //driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in']")).sendKeys("Iphone");

        // 2. xpath with multiple attribute     ex:- //input[@name="Search"][@placeholder="search]

        // 3. we have also xpath with and , or operator
        // ex- //input[@name="Search" and @placeholder="search"]
        // ex- //input[@name="Search" or @placeholder="search"]

        //4. xpath with text (below sell is a link text ) -> Inner xpath (not using any attribute)

        //5 . with text only element like h1 h2 and all  -> when we have only inner element

       // ex->  driver.findElement(By.xpath("//h2[text()='Raj']")).getText();

        driver.findElement(By.xpath("//*[text()='Sell']")).click();

        // 6. contains method
        // ex-  driver.findElement(By.xpath("//input[contains(@placeholder,'@Sear')]")).sendKeys("apple");


        // starts-with
        // ex-  driver.findElement(By.xpath("//input[starts-with(@placeholder,'@Sear')]")).sendKeys("apple");


        driver.quit();
    }
}
