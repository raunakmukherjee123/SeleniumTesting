package gettingStarted;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {
    public static void main(String[] args) {
        WebDriver webDriver=new ChromeDriver();

        webDriver.navigate().to("https://leetcode.com/");

        // set browser screen to full screen
        webDriver.manage().window().fullscreen();



//        System.out.println(webDriver.getCurrentUrl());
//
//        var pageSource=webDriver.getPageSource();
//
//        if(pageSource.contains("text"))
//        {
//            System.out.println("True");
//        }
//        else
//        {
//            System.out.println("False");
//        }

        //webDriver.close(); // close the screen






        System.out.println(webDriver.getCurrentUrl());
        System.out.println(webDriver.getTitle());

        System.out.println(webDriver.findElements(By.id("navbar_sign_in_button")).size());

        // click signin button
        // identify signin button using its id tag of html file

         By locator=By.id("navbar_sign_in_button");

        // if i can't find id tag
//        By locator=By.linkText("Log in");
//
//        System.out.println(webDriver.findElements(By.linkText("Log in")).size());

         // then pass this locator to webdriver to do operation on this UI
        WebElement signin_element=webDriver.findElement(locator);

        // perform "Click" operation on the UI
        signin_element.click();

        By txtUsername=By.name("username");

        WebElement username= webDriver.findElement(txtUsername);

        username.sendKeys("user");
    }
}

// selenium manager
