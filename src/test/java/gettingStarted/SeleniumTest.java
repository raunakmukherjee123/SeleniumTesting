package gettingStarted;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {
    public static void main(String[] args) {
        WebDriver webDriver=new ChromeDriver();

        webDriver.navigate().to("https://www.geeksforgeeks.org/explore?page=1&sortBy=submissions");

        // set browser screen to full screen
        webDriver.manage().window().fullscreen();



        System.out.println(webDriver.getCurrentUrl());

        var pageSource=webDriver.getPageSource();

        if(pageSource.contains("text"))
        {
            System.out.println("True");
        }
        else
        {
            System.out.println("False");
        }

        //webDriver.close(); // close the screen

       // By locator=By.id()
    }
}

// selenium manager
