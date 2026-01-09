package Day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

   public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.amazon.in/");



        driver.manage().window().maximize();   // maximize the window

        // locate search bar

        //driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Iphone 16");


        Boolean temp =  driver.findElement(By.id("nav-logo-sprites")).isDisplayed();

        if(temp){
            System.out.println("Visible");
        }
        else {
            System.out.println("not visible");
        }


        // link-text is not attribute of  an element

        driver.findElement(By.linkText("MX Player")).click();


        // which we should use linked text or partial linked text

       // link text -> have to pass full value
       // partial link text -> we can pass partial text like :- Playe // it can match with multiple link so not preferable
       // partial link text :- used for uniques

      // driver.findElement(By.partialLinkText("M Player")).click();



       // Tagname and class name :- Group of elements

       // ex :- want to calculated all link of a page

        driver.quit();




    }
}
