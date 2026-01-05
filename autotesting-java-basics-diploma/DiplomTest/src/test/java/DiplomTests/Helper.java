package DiplomTests;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Helper {
    private WebDriver driver;
    private WebDriverWait wait;

    private By newProductsBlockLocator = By.xpath("//aside[.//h2[normalize-space()='Новые поступления']]");
    private By anyProductInNewArrivalButton = By.xpath("//h2[normalize-space(text())='Новые поступления']/following::ul[contains(@class,'new-prod-slide')][1]//a[contains(@class,'add_to_cart_button')]");
    private By cartLocator = By.xpath("//a[text()='Корзина']");
    private By checkOutButton = By.cssSelector(".checkout-button");

    public Helper(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
    public void login(String email, String password) throws InterruptedException {
        driver.get("http://intershop5.skillbox.ru/");
        var loginButtonLocator = By.xpath("//a[contains(@href,'my-account')]");
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonLocator)).click();


        By usernameInputLocator = By.id("username");
        By passwordInputLocator = By.id("password");
        By loginSubmitLocator = By.name("login");


        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInputLocator)).sendKeys(email);
        driver.findElement(passwordInputLocator).sendKeys(password);
        driver.findElement(loginSubmitLocator).click();


        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(@href,'logout')]")
        ));

    }

    public void addNewProductToCart() throws InterruptedException {
        driver.get("http://intershop5.skillbox.ru/");

        var newProductsBlock = wait.until(ExpectedConditions.presenceOfElementLocated(newProductsBlockLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newProductsBlock);
        Thread.sleep(1500);

        var addToCartButton = driver.findElement(anyProductInNewArrivalButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartButton);

        driver.findElement(cartLocator).click();

        wait.until(ExpectedConditions.urlContains("/cart/"));
        Assert.assertTrue("URL страницы 'Корзина' неверный!", driver.getCurrentUrl().contains("/cart/"));
        Assert.assertTrue("Кнопка 'ОФОРМИТЬ ЗАКАЗ' не отображается!", driver.findElement(checkOutButton).isDisplayed());
    }

}
