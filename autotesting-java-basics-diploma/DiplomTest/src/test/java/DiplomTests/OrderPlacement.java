package DiplomTests;

import org.checkerframework.checker.units.qual.A;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OrderPlacement extends BaseTests{


    private By checkoutButton = By.cssSelector("a.checkout-button");
    private By firstNameInputLocator= By.id("billing_first_name");
    private By lastNameInputLocator = By.id("billing_last_name");
    private By countryLocator = By.id("select2-billing_country-container");
    private By adressLocator = By.id("billing_address_1");
    private By cityLocator = By.id("billing_city");
    private By stateLocator = By.id("billing_state");
    private By postecodeLocator = By.id("billing_postcode");
    private By phoneLocator = By.id("billing_phone");
    private By placeOrderButton = By.id("place_order");
    private By orderInfoBanner = By.cssSelector("h2.post-title");
    private By errorInfoBanner = By.cssSelector("div.woocommerce-NoticeGroup-checkout ul.woocommerce-error");


    @Test
    public void orderPlacement() throws InterruptedException {
        Helper helper = new Helper(driver, wait);
        helper.login("luchova@mail.ru","123qweasdzxc");
        helper.addNewProductToCart();

        driver.findElement(checkoutButton).click();
        driver.findElement(firstNameInputLocator).sendKeys("Вася");
        driver.findElement(lastNameInputLocator).sendKeys("Иванов");
        driver.findElement(adressLocator).sendKeys("Тест");
        driver.findElement(cityLocator).sendKeys("Тест");
        driver.findElement(stateLocator).sendKeys("Тест");
        driver.findElement(postecodeLocator).sendKeys("123456");
        driver.findElement(phoneLocator).sendKeys("1234567");
        driver.findElement(placeOrderButton).click();
        wait.until(ExpectedConditions.urlContains("/order-received/"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderInfoBanner));

        Assert.assertEquals("Не отображается информация о заказе", "Заказ получен",driver.findElement(orderInfoBanner).getText());

    }
     @Test
    public void orderPlacementEmptyFields() throws InterruptedException {
         Helper helper = new Helper(driver, wait);
         helper.login("luchova@mail.ru","123qweasdzxc");
         helper.addNewProductToCart();

         driver.findElement(checkoutButton).click();
         wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
         driver.findElement(placeOrderButton).click();
         wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".blockUI.blockOverlay")));
         wait.until(ExpectedConditions.visibilityOfElementLocated(errorInfoBanner));

         Assert.assertTrue("Информация об ошибке не отображается",driver.findElement( errorInfoBanner).isDisplayed());
         String text = driver.findElement(errorInfoBanner).getText();
         Assert.assertTrue("Текст ошибки не содержит 'обязательное поле'", text.contains("обязательное поле"));
    }








}
