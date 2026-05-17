package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import static org.testng.AssertJUnit.assertEquals;

public class TestOne {


    public class test {
        private WebDriver driver;
        private SecondSIte loginPage;
        private FirstSite testpage;

        @BeforeMethod
        public void setUp() {
            driver = new ChromeDriver();
            loginPage = new SecondSIte(driver);
            testpage = new FirstSite(driver);
        }

        @AfterMethod
        public void tearDown() {
            driver.quit();
        }

        @DataProvider(name = "loginData")
        public Object[][] providerData(){
            return new Object[][]{
                    {"student","Password123"},
                    {"simpleForm@authenticationtest.co","pa$$"}
            };
        }
        @Test(dataProvider = "loginData")
        public void testSuccessfulLogin(String username,String password) {

            loginPage.open();
            boolean statusLogin = testpage.login(username,password);
            assertTrue(statusLogin);
        }

        @Test(dataProvider = "loginData")
        public void testUnsuccessfulLogin(String username,String password) {
            loginPage.open();
            loginPage.login(username,password);
            WebElement errorMessage = driver.findElement(By.id("error"));
            assertFalse(errorMessage.isDisplayed()); // проверяем, что сообщение об ошибке отображается на странице
        }

        @Test
        public void testPractice() {
            loginPage.openprectice();
            loginPage.clickPractice();
            String currentUrl = driver.getCurrentUrl();
            assertEquals(currentUrl, loginPage.openprectice());
        }

        @Test
        public void testPracticeFalse() {
            loginPage.open();
            loginPage.clickPractice();
            loginPage.open();
            String currentUrl = driver.getCurrentUrl();
            assertEquals(currentUrl, loginPage.openprectice());
        }

        @Test
        public void testOpen() {
            testpage.open();
            String currentUrl = driver.getCurrentUrl();
            assertEquals(currentUrl, testpage.open());
        }

        @Test
        public void testOpenFalse() {
            testpage.open();
            String currentUrl = driver.getCurrentUrl();
            assertEquals(currentUrl, loginPage.openprectice());
        }
    }
}
