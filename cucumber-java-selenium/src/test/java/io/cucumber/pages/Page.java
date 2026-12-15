
package io.cucumber.pages;

import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.support.PageFactory;
import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;

public class Page {

    protected ChromeDriver driver;

    public Page(ChromeDriver driver) {
        this.driver = driver;
        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(5)), this);
        waitForPageLoad();
    }

    // Waits for the page to load.
    public void waitForPageLoad() {
        try {
            Thread.sleep(Duration.ofSeconds(5));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}
