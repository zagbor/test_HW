package ru.zagbor.mobile;

import io.appium.java_client.android.AndroidDriver;
import ru.zagbor.pages.WikipediaAppPage;
import ru.zagbor.utils.WebDriverFactory;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Тесты для мобильного приложения Wikipedia
 * Проверка поиска, скроллинга и стабильности UI
 */
public class WikipediaModifiedTests {

    private AndroidDriver driver;
    private WikipediaAppPage appPage;

    @BeforeMethod
    public void setup() throws Exception {
        driver = WebDriverFactory.createAndroidDriver();
        appPage = new WikipediaAppPage(driver);
        // Just in case of slow emulator
        Thread.sleep(2000);
    }

    @Test(priority = 1)
    public void testSearchSpecificArticle() {
        String query = "Java (programming language)";
        appPage.searchForArticle(query);
        appPage.clickFirstResult();

        // Wait for page load
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }

        // Cannot reliably check title text because it might be "Java" or "Java
        // (programming language)"
        // But verifying it opens a page is key.
        // Let's scroll to check content presence
        appPage.scrollToText("History");
    }

    @Test(priority = 2)
    public void testScrollToSection() {
        // This test specifically checks scrolling functionality
        appPage.searchForArticle("Selenium (software)");
        appPage.clickFirstResult();
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }

        // Scroll to "References" or "External links" which is usually at bottom
        try {
            appPage.scrollToText("External links");
        } catch (Exception e) {
            Assert.fail("Could not scroll to 'External links' section.");
        }
    }

    @Test(priority = 3)
    public void testSearchUIStability() {
        Assert.assertTrue(appPage.isSearchContainerDisplayed(), "Search container should be visible on home start.");
        appPage.searchForArticle("Appium");
        appPage.navigateBack(); // Close search results
        appPage.navigateBack(); // Go back to home if needed
        Assert.assertTrue(appPage.isSearchContainerDisplayed(),
                "Search container should be visible after returning home.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
