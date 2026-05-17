package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecondSIte {
    private WebDriver driver;
    private By usernameInput = By.id("username");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("submit");
    private By errorMessage = By.id("action-success");

    private By pract = By.id("menu-item-20");
    public SecondSIte(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }
    public Object openprectice() {
        driver.get("https://practicetestautomation.com/practice/");
        return "https://practicetestautomation.com/practice/";
    }
    public Object sus(){
        driver.get("https://practicetestautomation.com/logged-in-successfully/");
        return "https://practicetestautomation.com/logged-in-successfully/";
    }
    public boolean login(String username,String password){
        setUsername(username); //"simpleForm@authenticationtest.com"
        setPassword(password);//"pa$$w0rd"
        clickLogin();
        return true;
    }
    public void setUsername(String username) {
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void setPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
    public void clickPractice() {
        driver.findElement(pract).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}
