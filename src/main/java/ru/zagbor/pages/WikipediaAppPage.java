package ru.zagbor.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object для Android приложения Wikipedia
 * Содержит методы для взаимодействия с элементами приложения
 */
public class WikipediaAppPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Локаторы основных элементов приложения
    private final By SEARCH_CONTAINER = By.id("org.wikipedia.alpha:id/search_container");
    private final By SEARCH_INPUT_FIELD = By.id("org.wikipedia.alpha:id/search_src_text");
    private final By FIRST_RESULT_TITLE = By.id("org.wikipedia.alpha:id/page_list_item_title");
    private final By NAVIGATE_UP_BUTTON = AppiumBy.accessibilityId("Navigate up");
    private final By SKIP_BUTTON = By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button");
    private final By CLOSE_POPUP_BUTTON = By.id("org.wikipedia.alpha:id/closeButton"); // Update if needed
    // Article Webview content usually needs different handling, but if mapped to
    // native views:
    // org.wikipedia.alpha:id/view_page_header_image, etc.

    public WikipediaAppPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void skipOnboarding() {
        try {
            if (isElementPresent(SKIP_BUTTON)) {
                driver.findElement(SKIP_BUTTON).click();
            }
        } catch (Exception e) {
        }
    }

    private boolean isElementPresent(By locator) {
        try {
            return !driver.findElements(locator).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSearchContainerDisplayed() {
        skipOnboarding();
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_CONTAINER)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void searchForArticle(String query) {
        skipOnboarding();
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_CONTAINER)).click();
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT_FIELD));
        searchInput.sendKeys(query);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        } // Wait for results
    }

    public void clickFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(FIRST_RESULT_TITLE)).click();
    }

    public String getArticleTitle() {
        try {
            // Try standard Title ID if native
            try {
                WebElement title = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
                        "//android.widget.TextView[@resource-id='org.wikipedia.alpha:id/view_page_title_text']")));
                return title.getText();
            } catch (Exception e) {
                // Fallback to webview headers or generic text
                return driver.findElement(By.xpath("//android.view.View[@content-desc]/android.widget.TextView[1]"))
                        .getText();
            }
        } catch (Exception e) {
            // General fallback
            try {
                return driver
                        .findElement(AppiumBy
                                .androidUIAutomator("new UiSelector().className(\"android.widget.TextView\").index(0)"))
                        .getText();
            } catch (Exception ex) {
                return "";
            }
        }
    }

    public void scrollToText(String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\""
                        + text + "\"))"));
    }

    public void navigateBack() {
        try {
            driver.findElement(NAVIGATE_UP_BUTTON).click();
        } catch (Exception e) {
            driver.navigate().back();
        }
    }
}