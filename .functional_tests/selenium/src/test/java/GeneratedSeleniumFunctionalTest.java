import java.io.ByteArrayInputStream;
import java.net.URI;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

class GeneratedSeleniumFunctionalTest {

    /**
     * Create a headless WebDriver for the configured browser.
     * Honors SELENIUM_REMOTE_URL (grid), SELENIUM_BROWSER (chrome|edge), and
     * SELENIUM_BROWSER_BINARY (explicit browser path). Defaults to Chrome.
     * Selenium 4.25+ ships SeleniumManager, so the matching driver is resolved
     * automatically — no WebDriverManager needed.
     */
    static WebDriver createDriver(String remoteUrl) throws Exception {
        String[] flags = {"--headless=new", "--disable-gpu", "--no-sandbox",
                           "--disable-dev-shm-usage", "--remote-allow-origins=*"};
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            ChromeOptions ro = new ChromeOptions();
            ro.addArguments(flags);
            return new RemoteWebDriver(URI.create(remoteUrl).toURL(), ro);
        }
        String browser = System.getenv().getOrDefault("SELENIUM_BROWSER", "chrome").toLowerCase();
        String binary = System.getenv().getOrDefault("SELENIUM_BROWSER_BINARY", "");
        if (browser.equals("edge")) {
            EdgeOptions options = new EdgeOptions();
            options.addArguments(flags);
            if (!binary.isBlank()) { options.setBinary(binary); }
            return new EdgeDriver(options);
        }
        ChromeOptions options = new ChromeOptions();
        options.addArguments(flags);
        if (!binary.isBlank()) { options.setBinary(binary); }
        return new ChromeDriver(options);
    }

    /**
     * Capture a screenshot and attach it to the Allure report.
     * Called automatically on test failure.
     */
    static void captureScreenshot(WebDriver driver) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png",
                new ByteArrayInputStream(screenshot), ".png");
        } catch (Exception ignored) {
            // Driver may already be closed
        }
    }

    @Description("home page loads and renders")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    void home_page_loads_and_renders() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:61069");
        WebDriver driver = createDriver(remoteUrl);
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /");
            driver.get(baseUrl + "/");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: Whitelabel Error Page");
            assertFalse(driver.getPageSource().contains("Whitelabel Error Page"), "Text should not appear: Whitelabel Error Page");
            Allure.step("Assert text visible: Sign in to your account");
            assertTrue(driver.getPageSource().contains("Sign in to your account"), "Expected text on page: Sign in to your account");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("home navigates to /register")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    void home_navigates_to__register() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:61069");
        WebDriver driver = createDriver(remoteUrl);
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /");
            driver.get(baseUrl + "/");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Click element: a[href='/register']");
            btn = driver.findElement(By.cssSelector("a[href='/register']"));
            assertNotNull(btn, "Clickable element should exist: a[href='/register']");
            btn.click();
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: Whitelabel Error Page");
            assertFalse(driver.getPageSource().contains("Whitelabel Error Page"), "Text should not appear: Whitelabel Error Page");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("profile page loads and renders")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void profile_page_loads_and_renders() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:61069");
        WebDriver driver = createDriver(remoteUrl);
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /profile");
            driver.get(baseUrl + "/profile");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: Whitelabel Error Page");
            assertFalse(driver.getPageSource().contains("Whitelabel Error Page"), "Text should not appear: Whitelabel Error Page");
            Allure.step("Assert text visible: Sign in to your account");
            assertTrue(driver.getPageSource().contains("Sign in to your account"), "Expected text on page: Sign in to your account");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("profile navigates to /register")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void profile_navigates_to__register() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:61069");
        WebDriver driver = createDriver(remoteUrl);
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /profile");
            driver.get(baseUrl + "/profile");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Click element: a[href='/register']");
            btn = driver.findElement(By.cssSelector("a[href='/register']"));
            assertNotNull(btn, "Clickable element should exist: a[href='/register']");
            btn.click();
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: Whitelabel Error Page");
            assertFalse(driver.getPageSource().contains("Whitelabel Error Page"), "Text should not appear: Whitelabel Error Page");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("register page loads and renders")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void register_page_loads_and_renders() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:61069");
        WebDriver driver = createDriver(remoteUrl);
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /register");
            driver.get(baseUrl + "/register");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: Whitelabel Error Page");
            assertFalse(driver.getPageSource().contains("Whitelabel Error Page"), "Text should not appear: Whitelabel Error Page");
            Allure.step("Assert text visible: Registration");
            assertTrue(driver.getPageSource().contains("Registration"), "Expected text on page: Registration");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
}
