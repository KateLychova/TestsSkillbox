package DiplomTests;

import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.support.ui.ExpectedConditions;




public class MainPageTests extends BaseTests{



    private By headerMenuLocator = By.id("menu-primary-menu");
    private By catalogButton = By.xpath("//ul[@id='menu-primary-menu']//a[normalize-space()='Каталог']");
    private By myAccountButton = By.xpath("//ul[@id='menu-primary-menu']//a[normalize-space()='Мой аккаунт']");
    private By cartButton = By.xpath("//ul[@id='menu-primary-menu']//a[normalize-space()='Корзина']");
    private By checkoutButton = By.xpath("//ul[@id='menu-primary-menu']//a[normalize-space()='Оформление заказа']");
    private By newProductsBlockLocator = By.xpath("//aside[.//h2[normalize-space()='Новые поступления']]");
    private By labelNewLocator = By.xpath("(//aside[.//h2[normalize-space()='Новые поступления']]//span[@class='label-new'])[1]");
    private By searchFieldLocator=By.cssSelector("input.search-field");
    private By searchIcon = By.cssSelector(".searchsubmit");
    private By searchResultBanner = By.cssSelector("h1.entry-title");
    private By viewButtonPromoSection = By.cssSelector(".btn.promo-link-btn");
    private By saleLabelLocator =By.cssSelector("#accesspress_store_product-2 ul.new-prod-slide span.onsale");
    private By saleProductsBlockLocator = By.xpath("//aside[.//h2[normalize-space()='Распродажа']]");
    private By viewButtonNowOnSale = By.xpath("//h4[text()='Уже в продаже!']");
    private By footerLocator = By.id("colophon");
    private By contactHeader = By.xpath("//*[contains(text(), 'Контактная информация')]");
    private By phoneElement = By.xpath("//p[contains(., 'Телефон:')]");
    private By emailElement = By.xpath("//p[contains(., 'Email:')]");

    @Test
    public void goToCatalogFromHeaderMenu(){

        driver.findElement(catalogButton).click();
        wait.until(ExpectedConditions.urlContains("/product-category/catalog/"));

        Assert.assertTrue("URL страницы 'Каталог' неверный!", driver.getCurrentUrl().contains("/product-category/catalog/"));

    }
     @Test
     public void goToMyAccountFromHeaderMenu(){

         driver.findElement(myAccountButton).click();
         wait.until(ExpectedConditions.urlContains("/my-account/"));
         Assert.assertTrue("URL страницы 'Мой аккаунт' неверный!", driver.getCurrentUrl().contains("/my-account/"));

     }

     @Test
     public void goToChartFromHeaderMenu(){

         driver.findElement(cartButton).click();
         wait.until(ExpectedConditions.urlContains("/cart/"));
         Assert.assertTrue("URL страницы 'Корзина' неверный!", driver.getCurrentUrl().contains("/cart/"));

     }

     @Test
     public void goToPlacingOrderFRomHeaderMenu(){

         driver.findElement(checkoutButton).click();
         wait.until(ExpectedConditions.or(ExpectedConditions.urlContains("/checkout/"), ExpectedConditions.urlContains("/cart/")));

         var currentUrl = driver.getCurrentUrl();
         Assert.assertTrue("После нажатия не открылась нужная страница!", currentUrl.contains("/checkout/") || currentUrl.contains("/cart/"));

     }

     @Test
     public void searchField(){
        wait.until(ExpectedConditions.visibilityOfElementLocated (searchFieldLocator));

        driver.findElement(searchFieldLocator).sendKeys("Книги");
        driver.findElement(searchIcon).click();
        Assert.assertEquals("Неверно отображается поиск","РЕЗУЛЬТАТЫ ПОИСКА: “КНИГИ”",driver.findElement(searchResultBanner).getText());
     }

    @Test
    public void promoButtonOpensCategoryPage() {

        driver.findElement(viewButtonPromoSection).click();
        wait.until(ExpectedConditions.urlContains("/product-category/catalog/books/"));
        var currentUrl = driver.getCurrentUrl();

        Assert.assertTrue("Переход по кнопке 'Просмотреть' не открыл категорию 'Книги'!", currentUrl.contains("/product-category/catalog/books/"));
    }

    @Test
    public void firstProductHaveDiscountLabel() throws InterruptedException {
       var saleProductBlock = wait.until(ExpectedConditions.presenceOfElementLocated(saleProductsBlockLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saleProductBlock);
        Thread.sleep(1500);


        var labelSale = wait.until(ExpectedConditions.presenceOfElementLocated(saleLabelLocator));
        var labelText = labelSale.getAttribute("textContent");
        Assert.assertEquals("Лейбл первого товара неверный!", "Скидка!", labelText);
    }


    @Test
    public void firstSaleProductHasDiscount() {

        var saleBlock = driver.findElement(saleProductsBlockLocator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saleBlock);


        var oldPriceText = (String) ((JavascriptExecutor) driver).executeScript("return document.querySelector('del .woocommerce-Price-amount').textContent;");
        var newPriceText = (String) ((JavascriptExecutor) driver).executeScript("return document.querySelector('ins .woocommerce-Price-amount').textContent;");
        double oldPrice = Double.parseDouble(oldPriceText.replaceAll("[^\\d,]", "").replace(",", "."));
        double newPrice = Double.parseDouble(newPriceText.replaceAll("[^\\d,]", "").replace(",", "."));

        Assert.assertTrue("Новая цена не меньше старой!", newPrice < oldPrice);
    }

    @Test
    public void viewProductFromNowOnSale() {

        var viewButton =driver.findElement(viewButtonNowOnSale);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", viewButton);
        viewButton.click();

        wait.until(ExpectedConditions.urlContains("/?product=ipad-2020-32gb-wi-fi"));

        var productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.product_title")));
        Assert.assertEquals("iPad 2020 32gb wi-fi", productTitle.getText());
    }

    @Test
    public void productHasNewLablel() throws InterruptedException {

        var newProductsBlock = wait.until(ExpectedConditions.presenceOfElementLocated(newProductsBlockLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newProductsBlock);
        Thread.sleep(1500);
        var labelNew = wait.until(ExpectedConditions.presenceOfElementLocated(labelNewLocator));
        var labelText = labelNew.getAttribute("textContent");
        Assert.assertEquals("Лейбл  товара неверный!", "Новый!", labelText);

    }


    @Test
    public void contactInfo() throws InterruptedException {

        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.presenceOfElementLocated(footerLocator));
        Assert.assertTrue(" Заголовок 'Контактная информация' не найден!",driver.findElement( contactHeader).isDisplayed());
        Assert.assertTrue("Телефон не найден в футере!", driver.findElement(phoneElement).isDisplayed());
        Assert.assertTrue("Email не найден в футере!",driver.findElement( emailElement).isDisplayed());
    }






    }
