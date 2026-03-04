//package automationproject;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//
//public class seleniumAutomation {
//
//	WebDriverManager.chromedriver().setup();
//
//    // Launch browser
//    WebDriver driver = new ChromeDriver();
//
//    // Open website
//    driver.get("https://www.google.com");
//
//    // Maximize window
//    driver.manage().window().maximize();
//
//    // Print title
//    System.out.println("Title is: " + driver.getTitle());
//
//    // Close browser
//    driver.quit();
//}
//}


package automationproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class seleniumAutomation {

    public static void main(String[] args) {

        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://www.google.com");

        // Maximize window
        driver.manage().window().maximize();

        // Print title
        System.out.println("Title is: " + driver.getTitle());

        // Close browser
        driver.quit();
    }
}