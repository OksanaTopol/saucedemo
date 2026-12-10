import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import page.Browser;
import page.HomePage;
import page.LoginPage;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public class LoginTest {
    @Test(testName = "invalidLogin")
    public void invalidLogin()
    {
        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        new LoginPage().clickButton();
        String errorText = new LoginPage().errorText();
        String errorColor = new LoginPage().errorColor();
        chrome.quit();
        assertThat("Error text failed",errorText,is("Epic sadface: Username is required"));
        assertThat("Error color failed",errorColor,is("rgba(226, 35, 26, 1)"));
    }

    @Test(testName = "validLoginStandardUser")
    public void validLoginStandardUser(){
        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        new LoginPage().login("standard_user","secret_sauce");
        String logoText = new HomePage().title();
        HomePage homePage = new HomePage();
        boolean isMenuButtonDisplayed = homePage.isMenuButtonDisplayed();
        boolean isCartButtonDisplayed = homePage.isCartButtonDisplayed();
        String copyRightText = homePage.footer().copyRightText();
        boolean isSocialXDisplayed = homePage.footer().isSocialXDisplayed();
        boolean isSocialFacebookDisplayed = homePage.footer().isSocialFacebookDisplayed();
        boolean isSocialLinkedinDisplayed = homePage.footer().isSocialLinkedinDisplayed();
        chrome.quit();
        assertThat("Standard user successfully logged in",logoText,is("Swag Labs"));
        assertThat("Menu icon exists", isMenuButtonDisplayed, is(true));
        assertThat("Cart icon exists", isCartButtonDisplayed, is(true) );
        assertThat("Copyright exists",copyRightText , is("© 2026 Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy"));
        assertThat("Social icon X exists",isSocialXDisplayed,is(true));
        assertThat("Social icon socialFacebook exists",isSocialFacebookDisplayed,is(true));
        assertThat("Social icon socialLinkedin exists",isSocialLinkedinDisplayed,is(true));
    }

    @Test(testName = "invalidLoginLockedOutUser")
    public void invalidLoginLockedOutUser(){
        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        new LoginPage().login("locked_out_user","secret_sauce");
        String errorText = new LoginPage().errorText();
        String errorColor = new LoginPage().errorColor();
        chrome.quit();
        assertThat("Error text failed",errorText,is("Epic sadface: Sorry, this user has been locked out."));
        assertThat("Error color failed",errorColor,is("rgba(226, 35, 26, 1)"));
    }

    @Test(testName = "validLoginProblemUser")
    public void validLoginProblemUser(){
        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        new LoginPage().login("problem_user","secret_sauce");
        String logoText = new HomePage().title();
        chrome.quit();
        assertThat("Standard user successfully logged in",logoText,is("Swag Labs"));
    }

    @Test(testName = "validLoginPerformanceGlitchUser")
    public void validLoginPerformanceGlitchUser(){
        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        new LoginPage().login("performance_glitch_user","secret_sauce");
        String logoText = new HomePage().title();
        chrome.quit();
        assertThat("Standard user successfully logged in",logoText,is("Swag Labs"));
    }

    @Test(testName = "validLoginErrorUser")
    public void validLoginErrorUser(){
        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        new LoginPage().login("error_user","secret_sauce");
        String logoText = new HomePage().title();
        chrome.quit();
        assertThat("Standard user successfully logged in",logoText,is("Swag Labs"));
    }

    @Test(testName = "validLoginVisualUser")
    public void validLoginVisualUser(){
        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        new LoginPage().login("error_user","secret_sauce");
        String logoText = new HomePage().title();
        chrome.quit();
        assertThat("Standard user successfully logged in",logoText,is("Swag Labs"));
    }

    @Test(testName = "invalidLoginWithoutPassword")
    public void invalidLoginWithoutPassword() {
        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        new LoginPage().login("standard_user","");



        WebElement errorMessage = chrome.findElement(By.xpath("//div[contains(@class,'error')]"));
        String errorText = errorMessage.getText();
        String errorColor = errorMessage.getCssValue("background-color");
        chrome.quit();
        assertThat("Error text failed", errorText, is("Epic sadface: Password is required"));
        assertThat("Error color failed", errorColor, is("rgba(226, 35, 26, 1)"));
    }

    @Test(testName = "invalidLoginWithoutUsername")
    public void invalidLoginWithoutUsername(){        String url = "https://www.saucedemo.com/";
        WebDriver chrome = Browser.getChrome();
        chrome.get(url);
        chrome.manage().window().maximize();
        WebElement loginField = chrome.findElement(By.xpath("//input[@id='user-name']"));
        loginField.sendKeys("standard_user");
        WebElement button = chrome.findElement(By.xpath("//input[@id='login-button']"));
        button.click();
        WebElement errorMessage = chrome.findElement(By.xpath("//div[contains(@class,'error')]"));
        String errorText = errorMessage.getText();
        String errorColor = errorMessage.getCssValue("background-color");
        chrome.quit();
        assertThat("Error text failed",errorText,is("Epic sadface: Username is required"));
        assertThat("Error color failed",errorColor,is("rgba(226, 35, 26, 1)"));}
}
