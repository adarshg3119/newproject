package com.mini_project.Mobile_searchg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OnlineMobileSearch {

    WebDriver driver;
    String browser = "chrome";

    @BeforeMethod
    public void setUp() {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            throw new RuntimeException("Invalid Browser");
        }

        driver.get("https://www.amazon.in/");
        System.out.println("Launch the Browser");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Test
    public void test_launch() {
        try {
            driver.findElement(By.id("twotabsearchtextbox"))
                  .sendKeys("mobile smartphones under 30000" + Keys.ENTER);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[contains(.,'results for')]")
                )
            );

            System.out.println("Result Text: " + result.getText());
            String text = result.getText();

            if (text.contains("mobile smartphones under 30000")) {
                System.out.println("Search text validated");
            }
            if (text.matches(".*\\d+-\\d+.*")) {
                System.out.println("Page numbers validated");
            }
            if (text.matches(".*\\d+.*")) {
                System.out.println("Item count validated");
            }

            // Always pick the FIRST dropdown only
            WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//select[@id='s-result-sort-select'])[1]")
                )
            );
            Select select = new Select(dropdown);

            // Display dropdown options safely
            List<WebElement> options = getDropdownOptionsSafely(wait);
            System.out.println("Dropdown Options:");
            options.forEach(op -> System.out.println(op.getText()));
            System.out.println("Count of options: " + options.size());

            if (options.size() >= 4) {
                System.out.println("Options count validated");
            }

            // Select "Newest Arrivals"
            selectOptionSafely(wait, "Newest Arrivals");

            // Validate selected option
            String selected = getSelectedOptionSafely(wait);
            System.out.println("Selected Option: " + selected);

            if (selected.equalsIgnoreCase("Newest Arrivals")) {
                System.out.println("Newest Arrivals validated");
            }

        } catch (Exception e) {
            System.out.println("Error Occurred: " + e.getMessage());
        }
    }

    private List<WebElement> getDropdownOptionsSafely(WebDriverWait wait) {
        try {
            WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//select[@id='s-result-sort-select'])[1]")
                )
            );
            return new Select(dropdown).getOptions();
        } catch (StaleElementReferenceException e) {
            WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//select[@id='s-result-sort-select'])[1]")
                )
            );
            return new Select(dropdown).getOptions();
        }
    }

    private void selectOptionSafely(WebDriverWait wait, String visibleText) {
        try {
            WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("(//select[@id='s-result-sort-select'])[1]")
                )
            );
            new Select(dropdown).selectByVisibleText(visibleText);
        } catch (StaleElementReferenceException e) {
            WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("(//select[@id='s-result-sort-select'])[1]")
                )
            );
            new Select(dropdown).selectByVisibleText(visibleText);
        }
    }

    private String getSelectedOptionSafely(WebDriverWait wait) {
        try {
            WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//select[@id='s-result-sort-select'])[1]")
                )
            );
            return new Select(dropdown).getFirstSelectedOption().getText();
        } catch (StaleElementReferenceException e) {
            WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//select[@id='s-result-sort-select'])[1]")
                )
            );
            return new Select(dropdown).getFirstSelectedOption().getText();
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            System.out.println("Close the Browser");
            driver.quit();
        }
    }
}