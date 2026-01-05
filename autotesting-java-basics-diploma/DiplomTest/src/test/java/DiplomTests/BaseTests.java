package DiplomTests;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseTests {
    protected static WebDriver driver;
    protected static WebDriverWait wait;
    protected final String BASE_URL = "https://intershop5.skillbox.ru/";

    @BeforeClass
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterClass
    public static void tearDown() {
        driver.quit();
    }

    @Before
    public void openBasePage() {
        driver.navigate().to("https://intershop6.skillbox.ru/");
        driver.manage().deleteAllCookies();
        driver.navigate().to("https://intershop6.skillbox.ru/");
    }
}
