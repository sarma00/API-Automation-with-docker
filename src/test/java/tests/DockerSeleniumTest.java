package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.URL;


public class DockerSeleniumTest {

    @Test
    public void testGoogleTitle() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setBrowserName("chrome");

        // URL of Selenium Grid / Standalone Chrome in Docker
        WebDriver driver = new RemoteWebDriver(
                new URL("http://selenium:4444/wd/hub"), // we’ll use service name ‘selenium’ in docker-compose
                caps);

        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);
        Assert.assertTrue(title.contains("Google"));
        driver.quit();
    }
}
