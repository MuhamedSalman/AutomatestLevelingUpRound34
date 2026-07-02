package tasks; // Make sure this matches your project's package name

// Import all necessary Selenium and TestNG libraries
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

/**
 * Educational TestNG and Selenium Automation Class.
 * This class contains 4 tests to automate tasks on DuckDuckGo using Chrome and Firefox.
 */
public class TestAutomationTasks {

    // WebDriver is the main interface to control the web browsers.
    // We declare it here so all test methods in this class can use it.
    private WebDriver driver;

    // ==========================================
    // Configuration / Setup Methods
    // ==========================================

    /**
     * BeforeMethod annotation tells TestNG to run this method BEFORE each test case.
     * This is useful to set up the browser state (open the browser, maximize, set timeouts).
     */
    @BeforeMethod
    public void setUp() {
        // Initialize ChromeDriver to start a fresh Google Chrome browser session.
        driver = new ChromeDriver();

        // Maximize the browser window to make all elements visible on the screen.
        driver.manage().window().maximize();

        // Set an Implicit Wait. This tells the browser to wait up to 10 seconds
        // when trying to find any element before throwing a NoSuchElementException.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    /**
     * AfterMethod annotation tells TestNG to run this method AFTER each test case.
     * This is crucial to free up computer memory by closing the browser session.
     */
    @AfterMethod
    public void tearDown() {
        // quit() closes all open browser windows and safely terminates the WebDriver session.
        if (driver != null) {
            driver.quit();
        }
    }

    // ==========================================
    // Test Cases (Tests are run in priority order)
    // ==========================================

    /**
     * Test 1: Verifies the page title of DuckDuckGo.
     * Note: This test is designed to FAIL because the actual title of DuckDuckGo is NOT "Google".
     */
    @Test(priority = 1)
    public void test1DuckDuckGoTitle() {
        // 1. Navigate to the DuckDuckGo homepage
        driver.get("https://duckduckgo.com/");

        // 2. Assert.assertEquals compares the actual title with our expected title ("Google").
        // If they do not match, the test fails and prints the error message.
        Assert.assertEquals(driver.getTitle(), "Google", "Page title does not match 'Google'!");
    }

    /**
     * Test 2: Verifies that the DuckDuckGo logo is present on the page.
     * We use presenceOfElementLocated to ensure the element exists in the HTML DOM.
     */
    @Test(priority = 2)
    public void test2DuckDuckGoLogo() {
        // 1. Navigate to the DuckDuckGo homepage
        driver.get("https://duckduckgo.com/");

        // 2. WebDriverWait (Explicit Wait) waits for a specific condition on a specific element.
        // Here, we wait up to 10 seconds for the logo element to be present in the HTML code.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // By.cssSelector finds the element using CSS selectors. We look for a <picture> tag inside <main>
        // or any element with a class name containing 'themedImage_wrapper'.
        WebElement logo = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("main picture, [class*='themedImage_wrapper'], #logo_homepage_link")
        ));

        // 3. Assert.assertNotNull checks that the logo element was successfully found.
        Assert.assertNotNull(logo, "DuckDuckGo logo element is not present on the homepage!");
    }

    /**
     * Test 3: Searches for "Selenium WebDriver" in Chrome and checks the link of the first result.
     */
    @Test(priority = 3)
    public void testSearchSeleniumWebDriver() {
        // 1. Navigate to the DuckDuckGo homepage
        driver.get("https://duckduckgo.com/");

        // 2. Locate the search input field by its HTML attribute 'name="q"'
        WebElement searchBox = driver.findElement(By.name("q"));

        // 3. sendKeys types the search query into the search box.
        // Keys.ENTER simulates pressing the Enter key on the keyboard to submit the search.
        searchBox.sendKeys("Selenium WebDriver" + Keys.ENTER);

        // 4. Create an Explicit Wait to wait for the search results page to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 5. Wait until the first search result title link is present in the DOM.
        // DuckDuckGo uses data-testid='result-title-a' for search result links.
        WebElement firstResult = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("a[data-testid='result-title-a']")
        ));

        // 6. Get the 'href' attribute (the URL link) of the first search result
        String actualLink = firstResult.getAttribute("href");

        // 7. Assert that the URL matches the official Selenium documentation link
        Assert.assertEquals(actualLink, "https://www.selenium.dev/documentation/webdriver/",
                "The link of the first result is incorrect!");
    }

    // ==========================================
    // Firefox Test Case
    // ==========================================

    /**
     * Test 4: Searches for "TestNG" using Mozilla Firefox and checks the text of the 4th result.
     * Since this test specifically requires Firefox, we set up Firefox driver locally inside this method.
     */
    @Test(priority = 4)
    public void testSearchTestNGOnFirefox() {
        // 1. Initialize FirefoxDriver to start a Mozilla Firefox browser session.
        WebDriver firefoxDriver = new FirefoxDriver();
        firefoxDriver.manage().window().maximize();
        firefoxDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // We use a try-finally block to guarantee that the Firefox browser closes
        // even if the test fails in the middle.
        try {
            // 2. Navigate to DuckDuckGo in Firefox
            firefoxDriver.get("https://duckduckgo.com/");

            // 3. Find the search box and search for "TestNG"
            WebElement searchBox = firefoxDriver.findElement(By.name("q"));
            searchBox.sendKeys("TestNG" + Keys.ENTER);

            // 4. Set up an Explicit Wait for Firefox
            WebDriverWait wait = new WebDriverWait(firefoxDriver, Duration.ofSeconds(10));

            // 5. Wait for all search result title links to load and save them in a List
            List<WebElement> results = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.cssSelector("a[data-testid='result-title-a']")
            ));

            // 6. Assert that we have at least 4 results before trying to access the 4th item
            Assert.assertTrue(results.size() >= 4, "Found less than 4 search results!");

            // 7. Access the 4th result (Index 3 since Java lists are 0-indexed: 0, 1, 2, 3)
            String fourthResultText = results.get(3).getText();

            // 8. Assert that the text contains "testng" (Case-Insensitive).
            // Search rankings are dynamic and change daily. Using .contains() is a robust
            // practice because it checks if 'testng' is in the text, preventing easy failures.
            Assert.assertTrue(fourthResultText.toLowerCase().contains("testng"),
                    "The fourth search result text does not contain 'testng'! Actual text was: " + fourthResultText);
        } finally {
            // 9. The finally block ALWAYS runs, ensuring Firefox is closed.
            firefoxDriver.quit();
        }
    }
}