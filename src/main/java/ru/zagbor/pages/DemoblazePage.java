package ru.zagbor.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object для главной страницы магазина Demoblaze
 */
public class DemoblazePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы категорий товаров
    private final By phonesCategory = By.linkText("Phones");
    private final By laptopsCategory = By.linkText("Laptops");
    private final By monitorsCategory = By.linkText("Monitors");

    // Заголовки товаров на главной странице
    private final By productTitleLink = By.cssSelector(".card-title a");

    // Страница детального просмотра товара
    private final By productDetailTitle = By.cssSelector(".name");
    private final By addToCartButton = By.linkText("Add to cart");

    // Элементы шапки сайта
    private final By loginLink = By.id("login2");
    private final By contactLink = By.linkText("Contact");

    // Модальное окно контактов
    private final By contactModalTitle = By.id("exampleModalLabel");
    private final By contactCloseButton = By.xpath("//div[@id='exampleModal']//button[text()='Close']");

    public DemoblazePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLaptopsCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(laptopsCategory)).click();
    }

    public void clickPhonesCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(phonesCategory)).click();
    }

    public void clickFirstProduct() {
        // Ждем появления элементов и даем странице секунду на стабилизацию
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitleLink));
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }

        // Находим элементы заново и кликаем на первый
        WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(productTitleLink));
        firstProduct.click();
    }

    public String getProductTitleOnDetail() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productDetailTitle)).getText();
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public String handleAlertAndGetText() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public void openContactModal() {
        wait.until(ExpectedConditions.elementToBeClickable(contactLink)).click();
    }

    public boolean isContactModalDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(contactModalTitle)).isDisplayed();
    }

    public List<WebElement> getProducts() {
        // Wait for at least one product to be stale/refreshed
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productTitleLink));
    }
}
