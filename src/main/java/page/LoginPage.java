package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class LoginPage {

    WebDriver chrome = Browser.getChrome();
    WebElement loginField = chrome.findElement(By.xpath("//input[@id='user-name']"));
    WebElement passwordField = chrome.findElement(By.xpath("//input[@id='password']"));
    WebElement button = chrome.findElement(By.xpath("//input[@id='login-button']"));
    WebElement errorMessage = chrome.findElement(By.xpath("//div[contains(@class,'error')]"));

    public void login(String username,String password){
        loginField.sendKeys(username);
        passwordField.sendKeys(password);
        button.click();
    }
    public void clickButton(){
        button.click();
    }

    public String errorText(){
        return errorMessage.getText();
    }

    public String errorColor(){
        return errorMessage.getCssValue("background-color");
    }
}
