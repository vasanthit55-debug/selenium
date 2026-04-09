package tests;

import base.baseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class loginTest extends baseTest {
    @Test
    public void testValidLogin() throws InterruptedException {
        LoginPage loginpage=new LoginPage(driver);
        loginpage.enterUsername("admin@yourstore.com");
        loginpage.enterPassword("admin");
        loginpage.clickLogin();
        Thread.sleep(5000);
        System.out.println("Title : "+driver.getTitle());
        Assert.assertEquals(driver.getTitle(),"Just a moment...");
    }
}
