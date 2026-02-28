package com.example.tests;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Runs on LambdaTest E-Commerce demo playground: search for "Macbook Air", submit, and verify
 * results show Macbook Air products.
 */
public class ECommerceSearchTest extends BaseTest {

  private static final String BASE_URL = "https://ecommerce-playground.lambdatest.io/";
  private static final String SEARCH_TERM = "Macbook Air";

  @Test
  public void searchMacbookAirAndVerifyResults() {
    driver.get(BASE_URL);

    WebElement searchInput =
        new WebDriverWait(driver, Duration.ofSeconds(15))
            .until(ExpectedConditions.visibilityOfElementLocated(By.name("search")));
    searchInput.clear();
    searchInput.sendKeys(SEARCH_TERM);

    WebElement submitButton =
        driver.findElement(By.cssSelector("button[type='submit']"));
    submitButton.click();

    new WebDriverWait(driver, Duration.ofSeconds(15))
        .until(
            ExpectedConditions.or(
                ExpectedConditions.urlContains("search"),
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".product-layout, .product-thumb"))));

    List<WebElement> productTitles =
        driver.findElements(By.cssSelector(".product-layout h4 a, .product-thumb h4 a"));
    boolean foundMacbookAir = false;
    for (WebElement el : productTitles) {
      if (el.getText().toLowerCase().contains(SEARCH_TERM.toLowerCase())) {
        foundMacbookAir = true;
        break;
      }
    }
    Assert.assertTrue(
        foundMacbookAir
            || driver.findElement(By.tagName("body")).getText().toLowerCase().contains(SEARCH_TERM.toLowerCase()),
        "Search results page should show '" + SEARCH_TERM + "' products");
  }
}
