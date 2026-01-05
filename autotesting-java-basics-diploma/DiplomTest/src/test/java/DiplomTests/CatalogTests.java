package DiplomTests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;



public class CatalogTests  extends BaseTests{

    private By  catalogButtonHeader = By.xpath("//ul[@id='menu-primary-menu']//a[normalize-space()='Каталог']");
    private By booksCategorySidebar = By.xpath("//div[@id='secondary']//a[text()='Книги']");
    private By searchResultLocator = By.cssSelector("h1.entry-title");
    private By searchFieldLocator = By.cssSelector("input.search-field");
    private By searchIconLocator = By.cssSelector("button.searchsubmit");
    private By firstReadMoreButton = By.cssSelector("ul.products li:nth-of-type(1) a.button");
    private By firstAddToCartButton = By.xpath("(//a[contains(@class,'add_to_cart_button')])[1]");
    private By cartLocator = By.xpath("//a[text()='Корзина']");
    private By checkOutButton = By.cssSelector(".checkout-button");
    @Test
    public void goToCategoryBooksFromSidebar(){
        driver.findElement(catalogButtonHeader).click();
        driver.findElement(booksCategorySidebar).click();
        wait.until(ExpectedConditions.urlContains("/product-category/catalog/books/"));
        Assert.assertTrue("URL страницы  неверный!", driver.getCurrentUrl().contains("/product-category/catalog/books/"));
        Assert.assertEquals("Неверно отображается поиск", "КНИГИ",driver.findElement(searchResultLocator).getText());
    }

    @Test
    public void gotoCategoryBooksFromSerchField(){
        driver.findElement(catalogButtonHeader).click();
        driver.findElement(searchFieldLocator).sendKeys("книги");
        driver.findElement(searchIconLocator).click();
        Assert.assertEquals("Неверно отображается поиск","РЕЗУЛЬТАТЫ ПОИСКА: “КНИГИ”",driver.findElement(searchResultLocator).getText());
    }
     @Test
    public void goToProductDescription(){
        gotoCategoryBooksFromSerchField();

         var expectedTitle = driver.findElement(By.cssSelector("ul.products li:first-of-type h3")).getText();
         driver.findElement(firstReadMoreButton).click();
         var actualTitle = driver.findElement(By.cssSelector(".product_title.entry-title")).getText();
         Assert.assertEquals("Название товара не совпадает", expectedTitle, actualTitle);
    }

    @Test
    public void putProductToCartFromCatalog(){
        driver.findElement(catalogButtonHeader).click();
        driver.findElement(firstAddToCartButton).click();
        driver.findElement(cartLocator).click();
        Assert.assertTrue("URL страницы 'Корзина' неверный!", driver.getCurrentUrl().contains("/cart/"));
        Assert.assertTrue("Кнопка 'ОФОРМИТЬ ЗАКАЗ' не отображается!",driver.findElement( checkOutButton).isDisplayed());

    }
}
