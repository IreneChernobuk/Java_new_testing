import configs.TestConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomePageTests {
    WebDriver driver;
    TestConfig config = new TestConfig();

    private static final String BASE_URL = "https://bonigarcia.dev/selenium-webdriver-java";

    @BeforeEach
    void setup() {
        driver = new ChromeDriver();
        driver.get(config.getBaseUrl());
       // driver.get(BASE_URL);
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void openHomePageTest() {
        String actual_title = driver.getTitle();
        assertEquals("Hands-On Selenium WebDriver with Java", actual_title);
    }

    @Test
    void openWebFormTest() {
        String webFormURL = "/web-form.html";
        driver.findElement(By.xpath("//a[@href='web-form.html']")).click();
        String currentUrl = driver.getCurrentUrl();
        WebElement title = driver.findElement(By.className("display-6"));
        assertEquals(BASE_URL + webFormURL, currentUrl);
        assertEquals("Web form", title.getText());
    }

    @Test
    void openNavigationTest() {
        String navigationURL = "/navigation1.html";
        driver.findElement(By.xpath("//a[@href='navigation1.html']")).click();
        String currentURL = driver.getCurrentUrl();
        WebElement title = driver.findElement(By.className("display-6"));
        assertEquals(BASE_URL + navigationURL, currentURL);
        assertEquals("Navigation example", title.getText());
    }

    @Test
    void openAllLinks() throws InterruptedException {
        int qtyLinks = 0;
        List<WebElement> chapters = driver.findElements(By.cssSelector("h5.card-title"));
        for (WebElement chapter : chapters) {
            List<WebElement> links = chapter.findElements(By.xpath(".//../a"));
            qtyLinks += links.size();
            System.out.println(chapter.getText());
            for (WebElement link : links) {
                System.out.println(link.getText());
                link.click();
                //    Thread.sleep(1000);
                driver.navigate().back();
            }
        }
        assertEquals(6, chapters.size());
        assertEquals(27, qtyLinks);
    }

    @Test
    void submitForm() {
        WebElement webFormButton = driver.findElement(By.xpath("//a[@href='web-form.html']"));
        webFormButton.click();

        WebElement selectElemnt = driver.findElement(By.name("my-select"));
        Select select = new Select(selectElemnt);
        String actualText = select.getFirstSelectedOption().getText();
        assertEquals("Open this select menu", actualText);

        select.selectByIndex(2);
        assertEquals("Two", select.getFirstSelectedOption().getText());

    }


}




