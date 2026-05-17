package org.example;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.testng.Assert.assertTrue;

public class TestTwo {
    private WebDriver driver;
    private FirstSite testpage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        testpage = new FirstSite(driver);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @DataProvider(name = "loginDataSus")
    public Object[][] providerDataSus() {
        return new Object[][]{
                {"simpleForm@authenticationtest.com", "pa$$w0rd"},
        };
    }

    @DataProvider(name = "loginDataFal")
    public Object[][] providerDataFal() {
        return new Object[][]{
                {"simpleForm@authenticationtest.com", ""},
                {"", "pa$$w0rd"}
        };
    }

    @Test(dataProvider = "loginDataSus")
    public void testLoginHttpSus(String username, String password) {
        testpage.openTwo();
        boolean statusLogin = testpage.login(username, password);
        assertTrue(statusLogin);
    }

    @Test(dataProvider = "loginDataFal")
    public void testLoginHttpFal(String username, String password) {
        testpage.openTwo();
        boolean statusLogin = testpage.login(username, password);
        assertTrue(statusLogin);
    }
}

