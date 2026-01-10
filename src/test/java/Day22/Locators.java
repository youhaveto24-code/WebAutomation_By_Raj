package Day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Locators {

    public static void main(String[] args) {

        // Step 1: Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Step 2: Open Amazon website
        driver.get("https://www.amazon.in/");

        // Step 3: Maximize browser window
        driver.manage().window().maximize();

        // ------------------ ID Locator Example ------------------
        // Locate search box using ID and type value
        // driver.findElement(By.id("twotabsearchtextbox"))
        //       .sendKeys("Iphone 16");

        // ------------------ isDisplayed() Example ------------------
        // Check whether Amazon logo is visible
        /*
        boolean isLogoVisible =
                driver.findElement(By.id("nav-logo-sprites")).isDisplayed();

        if (isLogoVisible) {
            System.out.println("Logo is Visible");
        } else {
            System.out.println("Logo is not Visible");
        }
        */

        // ------------------ Link Text Locator ------------------
        // LinkText is NOT an attribute, it uses visible text
        // Must pass exact text
        // driver.findElement(By.linkText("MX Player")).click();

        // ------------------ Partial Link Text Locator ------------------
        // Partial link text matches partial visible text
        // Risky if multiple matches exist
        // Use only when link text is unique
        // driver.findElement(By.partialLinkText("M Player")).click();

        // ------------------ ClassName Locator ------------------
        // Used for group of elements (multiple elements)
        // Example: Fetch all header links
        List<WebElement> headerLinks =
                driver.findElements(By.className("nav-li"));

        System.out.println("Total number of header links: "
                + headerLinks.size());

        // ------------------ TagName Locator ------------------
        // Fetch all anchor (<a>) tags on the page
        List<WebElement> allLinks =
                driver.findElements(By.tagName("a"));

        System.out.println("Total number of <a> links: "
                + allLinks.size());

        // ------------------ Image Count Example ------------------
        // To count images, use tagName "img"
        // List<WebElement> images = driver.findElements(By.tagName("img"));
        // System.out.println("Total images: " + images.size());

        // Step 4: Close browser
        driver.quit();
    }
}
