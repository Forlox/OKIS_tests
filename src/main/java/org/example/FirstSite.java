package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

class FirstSite {
    private WebDriver driver;
    private By usernameInput = By.id("email");
    private By passwordInput = By.id("password");
    private By loginButton =  By.cssSelector("input[value='Log In']");



    public FirstSite(WebDriver driver) {
        this.driver = driver;
    }
    public String open() {
        driver.get("https://authenticationtest.com/");
        return "https://authenticationtest.com/";
    }
    public boolean login(String username,String password){
        setUsername(username); //"simpleForm@authenticationtest.com"
        setPassword(password);//"pa$$w0rd"
        clickLogin();
        return true;
    }
    public void openTwo(){
        driver.get("https://authenticationtest.com/simpleFormAuth/");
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

}
