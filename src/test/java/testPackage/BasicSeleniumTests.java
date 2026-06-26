package testPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BasicSeleniumTests {
    @Test
    public void basicSeleniumTests() {
        WebDriver driver = new ChromeDriver();
        driver.quit();
    }

}
