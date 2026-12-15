
package io.cucumber.pages.tables;

import io.appium.java_client.support.FindBy;
import io.cucumber.pages.Page;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class DataTables extends Page {

    public DataTables(ChromeDriver driver) {
        super(driver);
    }

    // Gets all data rows from Example 1.
    @FindBy(css = "#table1 tbody tr")
    private List<WebElement> rows;

    // Returns all data rows from Example 1.
    public List<WebElement> getRows() {
        return rows;
    }
}
