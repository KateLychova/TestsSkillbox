package DiplomTests;

import org.junit.*;
import org.openqa.selenium.By;

import org.openqa.selenium.support.ui.ExpectedConditions;




public class RegistrationTests  extends BaseTests{



    private final String existingEmail = "luchova@mail.ru";
    private final String existingPassword = "123qweasdzxc";

    private By loginButtonLocator = By.cssSelector(".login-woocommerce");
    private By registerButtonLocator = By.cssSelector("button.custom-register-button");
    private  By usernameInputLocator = By.id("username");
    private  By passwordInputLocator = By.id("password");
    private  By regUsernameLocator = By.id("reg_username");
    private  By regEmailLocator = By.id("reg_email");
    private  By regPasswordLocator = By.id("reg_password");
    private  By loginSubmitLocator = By.cssSelector("button[name='login']");
    private  By registerSubmitLocator = By.cssSelector("button[name='register']");
    private  By logoutButtonLocator = By.cssSelector("a.logout");
    private  By accountEmailLocator = By.cssSelector(".woocommerce-MyAccount-content strong");
    private  By registrationTitleLocator = By.cssSelector("h2.post-title");
    private  By registrationMessageLocator = By.cssSelector(".content-page div");
    private  By errorMessageLocator = By.cssSelector(".woocommerce-error li");

    @Test
    public void logIn() throws InterruptedException {
        Helper helper = new Helper(driver, wait);
        helper.login(existingEmail, existingPassword);

        wait.until(ExpectedConditions.urlContains("/my-account/"));
        Assert.assertTrue("URL страницы 'Мой аккаунт' неверный!", driver.getCurrentUrl().contains("/my-account/"));
        Assert.assertTrue("Кнопка выйти не отображается",driver.findElement(logoutButtonLocator).isDisplayed() );



    }
    @Test
    public void logOut() throws InterruptedException {
        logIn();
        driver.findElement(logoutButtonLocator).click();
        Assert.assertTrue("Кнопка войти не отображается",driver.findElement(loginButtonLocator).isDisplayed() );
    }


    @Test
    public void registerNewUser () {

        long suffix = System.currentTimeMillis() % 10000;
        String username = "user" + suffix;
        String email = username + "@autotest.ru";
        String password = "123qweasdzxc";

        wait.until(ExpectedConditions.elementToBeClickable(loginButtonLocator)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerButtonLocator)).click();
        driver.findElement(regUsernameLocator).sendKeys(username);
        driver.findElement(regEmailLocator).sendKeys(email);
        driver.findElement(regPasswordLocator).sendKeys(password);
        driver.findElement(registerSubmitLocator).click();

        Assert.assertEquals("Регистрация", driver.findElement(registrationTitleLocator).getText().trim());
        Assert.assertEquals("Регистрация завершена", driver.findElement(registrationMessageLocator).getText().trim());


    }



 @Test
    public void logInWithWrongPassword(){
        driver.findElement( loginButtonLocator).click();
        driver.findElement(usernameInputLocator).sendKeys(existingEmail);
        driver.findElement(passwordInputLocator).sendKeys("wrongpassword");
        driver.findElement(loginSubmitLocator).click();
        var errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageLocator)).getText();
        Assert.assertTrue("Ошибка при неверном пароле не отображается", errorMessage.contains("неверный"));


    }
    @Test
    public void logInWithWrongEmail() {
        driver.findElement( loginButtonLocator).click();
        driver.findElement(usernameInputLocator).sendKeys("wrong@mail.ru");
        driver.findElement(passwordInputLocator).sendKeys("123qweasdzxc");
        driver.findElement(loginSubmitLocator).click();

        var errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageLocator)).getText();
        Assert.assertTrue("Ошибка при неверном email не отображается", errorMessage.contains("Неизвестный адрес почты"));
    }

    @Test
    public void registerWithExistingEmail() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonLocator)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerButtonLocator)).click();

        driver.findElement(regUsernameLocator).sendKeys("anyuser");
        driver.findElement(regEmailLocator).sendKeys(existingEmail);
        driver.findElement(regPasswordLocator).sendKeys("123qweasdzxc");
        driver.findElement(registerSubmitLocator).click();

        var errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageLocator)).getText();

        Assert.assertTrue("Ошибка при существующем email не отображается",
                errorMessage.contains("Error: Учетная запись с такой почтой уже зарегистировавана."));
    }






}
