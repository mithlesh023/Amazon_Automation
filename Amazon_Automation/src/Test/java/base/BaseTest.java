package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;


public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().clearDriverCache().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
