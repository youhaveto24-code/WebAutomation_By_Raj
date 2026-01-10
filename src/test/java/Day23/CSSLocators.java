package Day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {
    static void main()  {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demo.nopcommerce.com");
        driver.manage().window().maximize();            // maximise the broswer window

        // 1. tag#id        "input#small-searchterms"  before using this we can verify these in dev tool

       // driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("phone");

        // we can remove tag name but # should be there
        // driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("phone");



        //2 . tag.class   if there is space in class we can ignore the 2nd one after space
//        driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Raj");


        // we can remove tag name but # should be there
        // driver.findElement(By.cssSelector(".search-box-text")).sendKeys("phone");

       //3 tag[attribute ='']
//        driver.findElement(By.cssSelector("input[placeholder = 'Search store']")).sendKeys("Raj");
//        driver.findElement(By.cssSelector("[placeholder = 'Search store']")).sendKeys("Raj");

        //4 tag+class+attribute :-  tag.classname[attribute= "value"]


        driver.findElement(By.cssSelector("input.search-box-text[name = 'q']")).sendKeys("Raj");
        //driver.findElement(By.cssSelector(".search-box-text[name = 'q']")).sendKeys("Raj");



        driver.quit();


    }
}
