package ru.zagbor.web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.zagbor.pages.DemoblazePage;
import ru.zagbor.utils.WebDriverFactory;

/**
 * Тесты для интернет-магазина Demoblaze
 * Проверяются основные сценарии работы с сайтом
 */
public class DemoblazeTests {

    private WebDriver driver;
    private DemoblazePage demoblazePage;
    private static final String BASE_URL = "https://www.demoblaze.com/";

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = WebDriverFactory.createDriver();
        driver.get(BASE_URL);
        demoblazePage = new DemoblazePage(driver);
    }

    @Test
    public void testCategoryNavigation() {
        demoblazePage.clickLaptopsCategory();
        // Simple verification: in a real app check specific items, here we check items
        // are present
        Assert.assertFalse(demoblazePage.getProducts().isEmpty(),
                "Laptops should be displayed after clicking category.");
    }

    @Test
    public void testOpenProduct() {
        demoblazePage.clickPhonesCategory();
        demoblazePage.clickFirstProduct();
        String title = demoblazePage.getProductTitleOnDetail();
        Assert.assertNotNull(title, "Product title should not be null on detail page.");
        Assert.assertFalse(title.isEmpty(), "Product title should not be empty.");
    }

    @Test
    public void testAddToCart() {
        demoblazePage.clickLaptopsCategory();
        demoblazePage.clickFirstProduct();
        demoblazePage.clickAddToCart();

        String alertText = demoblazePage.handleAlertAndGetText();
        Assert.assertEquals(alertText, "Product added", "Alert text should verify product addition.");
    }

    @Test
    public void testContactModal() {
        demoblazePage.openContactModal();
        Assert.assertTrue(demoblazePage.isContactModalDisplayed(), "Contact modal should be displayed.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
