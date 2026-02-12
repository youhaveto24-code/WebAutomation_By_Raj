package DAY42;

import org.testng.annotations.Test;

public class FirstTestCase {

    @Test (priority = 1)
    void openApp(){
        System.out.println("Opening App");
    }
    @Test(priority = 2)
    void LoginApp(){
        System.out.println("doing  login");
    }
    @Test(priority = 3)
    void LogOutApp(){
        System.out.println("doing logout App");
    }
}
