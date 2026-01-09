package Day21;

/*     Test case
        Launch Browser (Chrome)
        Open URL (demo.open.cart.com)
        validate title should be "your store"
        close browser

 */

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class FirstTest {
    public static void main(String[] args) {
        // System.out.println("Automation Steps");

        //ChromeDriver driver1 = new ChromeDriver(); // it has one constructor which will open chrome automatically
        WebDriver driver = new ChromeDriver(); // in this way we can also do

        // most of the time we prefer 2nd option cause in that we can change the driver of any nrowser

        driver.get("https://www.opencart.com/index.php?route=cms/demo");  // it will open an url

        // validate title
        String str =  driver.getTitle();
        if(str.equals("OpenCart - Demo")){
            System.out.println("Test Passed");
        }
        else {
            System.out.println("Test failed");
        }

        // close the broswer

        driver.close();

        // driver.quit();

        // we can use both to quit






    }
}
