
package io.cucumber.glue.homepage;

import io.cucumber.java.en.Given;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.WebElement;
import io.cucumber.data.homepage.HomePageData;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Home extends Context {

  io.cucumber.pages.homepage.Home homePage;

  public Home(Manager manager) {
    super(manager);
    homePage = new io.cucumber.pages.homepage.Home(getDriver());
  }

  // Verifies that all expected examples are displayed on the homepage.
  @Given("an example Home Page step")
  public void exampleHomePageStep() {

    // Stores the actual example names displayed on the homepage.
    List<String> actualLinks = new ArrayList<>();

    for (WebElement link : homePage.getLinks()) {
      String linkTitle = link.getAttribute("title");

      // Removes the description after the example name.
      String exampleName = linkTitle.split(" - ")[0].trim();

      actualLinks.add(exampleName);
    }

    System.out.println("Actual Links: " + actualLinks);

    // Identifies expected examples missing from the homepage.
    List<String> missingLinks = new ArrayList<>();

    for (String expected : HomePageData.EXPECTED_LINKS) {
      if (!actualLinks.contains(expected)) {
        missingLinks.add(expected);
      }
    }

    // Identifies additional examples not included in the requirements.
    List<String> extraLinks = new ArrayList<>();

    for (String actual : actualLinks) {
      if (!HomePageData.EXPECTED_LINKS.contains(actual)) {
        extraLinks.add(actual);
      }
    }

    System.out.println("Missing Links: " + missingLinks);
    System.out.println("Extra Links: " + extraLinks);

    assertTrue(missingLinks.isEmpty(),
            "Missing expected links: " + missingLinks);
  }
}
