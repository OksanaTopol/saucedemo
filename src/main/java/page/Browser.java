package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Browser {

    static WebDriver chrome;

    private Browser(){

    }

    public static WebDriver getChrome(){
        if(chrome == null){
            chrome = new ChromeDriver();
            chrome.manage().window().maximize();
            chrome.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
            return chrome;
        }
        return chrome;
    }
}
