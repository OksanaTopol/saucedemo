package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage {
    WebDriver chrome = Browser.getChrome();
    WebElement logo = chrome.findElement(By.xpath("//div[contains(@class,'app_logo')]"));
    WebElement menuButton = chrome.findElement(By.xpath("//button[@id='react-burger-menu-btn']"));
    WebElement cartButton = chrome.findElement(By.xpath("//div[@id='shopping_cart_container']"));


    public String title(){
        return logo.getText();
    }


    public boolean isMenuButtonDisplayed() {
        return menuButton.isDisplayed();
    }

    public boolean isCartButtonDisplayed() {
        return cartButton.isDisplayed();
    }

    public List<Item> items(){
        return chrome
                .findElements(By.xpath("//div[@class='inventory_item']"))
                .stream()
                .map(Item::new)
                .toList();
    }

    public static class Item {

        WebElement itemRoot;

        public Item(WebElement webElement){
            itemRoot = webElement;
        }

        public WebElement name(){
            return itemRoot.findElement(By.xpath(".//div[@class='inventory_item_name'"));
        };
    }

    public Footer footer(){
        return new Footer();
    }

    public class Footer {
        WebElement footerRoot = chrome.findElement(By.xpath("//footer"));
        WebElement copyRight = footerRoot.findElement(By.xpath(".//div[@class='footer_copy']"));
        WebElement socialX = footerRoot.findElement(By.xpath(".//a[contains(@data-test,'social-x')]"));
        WebElement socialFacebook = footerRoot.findElement(By.xpath(".//a[contains(@data-test,'social-facebook')]"));
        WebElement socialLinkedin = footerRoot.findElement(By.xpath(".//a[contains(@data-test,'social-linkedin')]"));

        public String copyRightText(){
            return copyRight.getText();
        }
        public boolean isSocialXDisplayed(){
            return socialX.isDisplayed();
        }
        public boolean isSocialFacebookDisplayed(){
            return socialFacebook.isDisplayed();
        }
        public boolean isSocialLinkedinDisplayed(){
            return socialLinkedin.isDisplayed();
        }

    }


}

