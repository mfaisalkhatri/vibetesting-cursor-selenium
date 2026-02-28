package com.example.core;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * Creates a WebDriver instance. When TestMu AI username and access key are set via environment
 * variables, returns a RemoteWebDriver for TestMu AI (Windows 11, latest Chrome). Otherwise
 * returns a local Chrome driver using Selenium's built-in driver management.
 */
public final class DriverFactory {
  private static final String TESTMU_USER_ENV = "TESTMU_USERNAME";
  private static final String TESTMU_KEY_ENV = "TESTMU_ACCESS_KEY";
  private static final String TESTMU_GRID_URL = "https://hub.lambdatest.com/wd/hub";

  private DriverFactory() {}

  public static WebDriver create() {
    String username = System.getenv(TESTMU_USER_ENV);
    String accessKey = System.getenv(TESTMU_KEY_ENV);

    if (username != null && !username.isBlank() && accessKey != null && !accessKey.isBlank()) {
      return createTestMuDriver(username.trim(), accessKey.trim());
    }
    return createLocalChromeDriver();
  }

  /**
   * Remote WebDriver for TestMu AI: Windows 11, latest Chrome. Credentials from environment
   * variables TESTMU_USERNAME and TESTMU_ACCESS_KEY.
   */
  private static WebDriver createTestMuDriver(String username, String accessKey) {
    // W3C-compliant capabilities for LambdaTest/TestMu AI:
    // put auth + vendor options under "LT:Options" (not top-level), per the capabilities generator.
    ChromeOptions browserOptions = new ChromeOptions();
    browserOptions.setPlatformName("Windows 11");
    browserOptions.setBrowserVersion("latest");

    Map<String, Object> ltOptions = new HashMap<>();
    ltOptions.put("username", username);
    ltOptions.put("accessKey", accessKey);
    ltOptions.put("project", "selenium-java-project");
    ltOptions.put("build", "testng-suite");
    ltOptions.put("name", "E-Commerce search: Macbook Air");
    ltOptions.put("selenium_version", "4.0.0");
    ltOptions.put("w3c", true);
    browserOptions.setCapability("LT:Options", ltOptions);

    URL gridUrl;
    try {
      gridUrl = new URL(TESTMU_GRID_URL);
    } catch (MalformedURLException e) {
      throw new RuntimeException("Invalid TestMu grid URL: " + TESTMU_GRID_URL, e);
    }

    WebDriver driver = new RemoteWebDriver(gridUrl, browserOptions);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    return driver;
  }

  /** Local Chrome using Selenium's built-in driver management (no WebDriverManager). */
  private static WebDriver createLocalChromeDriver() {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--window-size=1400,900");
    WebDriver driver = new ChromeDriver(options);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    return driver;
  }
}
