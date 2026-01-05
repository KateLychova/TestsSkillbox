package DiplomTests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartTests extends BaseTests{
    private final String coupon = "sert500";
    private By firstAddToCartButtonSale = By.xpath("//aside[.//h2[normalize-space()='Распродажа']]//a[contains(@class,'add_to_cart_button')]");
    private By cartLocator = By.xpath("//a[text()='Корзина']");
    private By checkOutButton = By.cssSelector(".checkout-button");
    private By removeProductIconLocator = By.cssSelector("td.product-remove a.remove");
    private By restoreLocator = By.cssSelector(".restore-item");
    private By messageContainerLocator = By.cssSelector(".woocommerce-message");
    private By couponeInputField = By.id("coupon_code");
    private By  applyCouponButton = By.cssSelector("button[name='apply_coupon']");
    private By discountRow = By.cssSelector("tr.cart-discount");
    private By invalidCouponMessage = By.cssSelector("ul.woocommerce-error li");
    private By saleProductsBlockLocator = By.xpath("//aside[.//h2[normalize-space()='Распродажа']]");

    @Test
    public void putFirstDiccountProductToChart() throws InterruptedException {
         wait.until(ExpectedConditions.presenceOfElementLocated(saleProductsBlockLocator));
         var addToCartButton = driver.findElement(firstAddToCartButtonSale);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCartButton);
        Thread.sleep(1000);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartButton);
        driver.findElement(cartLocator).click();

        Assert.assertTrue("URL страницы 'Корзина' неверный!", driver.getCurrentUrl().contains("/cart/"));
        Assert.assertTrue("Кнопка 'ОФОРМИТЬ ЗАКАЗ' не отображается!", driver.findElement(checkOutButton).isDisplayed());
    }

    @Test
    public void deleteProductFromCart() throws InterruptedException {
        putFirstDiccountProductToChart();
        driver.findElement(removeProductIconLocator).click();
         wait.until(ExpectedConditions.visibilityOfElementLocated(messageContainerLocator));
        Assert.assertTrue("Кнопка вернуть не отображается",driver.findElement(restoreLocator).isDisplayed() );
        Assert.assertEquals("Корзина не пуста", "Корзина пуста.",driver.findElement(By.cssSelector("p.cart-empty")).getText());
    }

    @Test
    public void restoreDeletedProduct() throws InterruptedException {
        deleteProductFromCart();
        driver.findElement(restoreLocator).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkOutButton));
        Assert.assertTrue("Кнопка 'ОФОРМИТЬ ЗАКАЗ' не отображается!", driver.findElement(checkOutButton).isDisplayed());

    }

   @Test
    public void addCouponToProductInCart() throws InterruptedException {
       putFirstDiccountProductToChart();
       driver.findElement(couponeInputField).sendKeys(coupon);
       driver.findElement(applyCouponButton).click();
       wait.until(ExpectedConditions.visibilityOfElementLocated(discountRow));
       Assert.assertTrue("Поле 'Скидка' не отображается после применения купона!", driver.findElement(discountRow).isDisplayed());

   }

   @Test
    public void addNotValidCoupon() throws InterruptedException {
       putFirstDiccountProductToChart();
       driver.findElement(couponeInputField).sendKeys("srt50");
       driver.findElement(applyCouponButton).click();
       wait.until(ExpectedConditions.visibilityOfElementLocated(invalidCouponMessage));
       Assert.assertEquals("Не отображается сообщение о неверном купоне", "Неверный купон.",driver.findElement(invalidCouponMessage).getText());

   }

    }


