
package io.cucumber.pages.homepage;

import io.appium.java_client.support.FindBy;
import io.cucumber.pages.Page;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Home extends Page {

  public Home(ChromeDriver driver) {
    super(driver);
    System.out.println("Homepage title is : " + getTitle().getText());
  }

  // Gets the homepage heading.
  @FindBy(css = "h1")
  private WebElement title;

  // Gets the complete homepage example entries.
  @FindBy(css = "ul li[title]")
  private List<WebElement> links;

  // Returns the homepage heading.
  public WebElement getTitle() {
    return title;
  }

  // Returns all homepage example entries.
  public List<WebElement> getLinks() {
    return links;
  }

  // Refreshes the homepage.
  public void refresh() {
    driver.navigate().refresh();
    System.out.println("Refreshed page");
  }
}
