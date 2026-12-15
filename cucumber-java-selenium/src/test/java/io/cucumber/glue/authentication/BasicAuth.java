
package io.cucumber.glue.authentication;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.By;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BasicAuth extends Context {

    public BasicAuth(Manager manager) {
        super(manager);
    }

    // Registers valid credentials for browser authentication.
    @Given("valid credentials are supplied")
    public void supplyValidCredentials() {
        ((HasAuthentication) getDriver())
                .register(() -> new UsernameAndPassword("admin", "admin"));

        System.out.println("Basic Auth credentials registered.");

    }

    // Opens the Basic Auth example page.
    @When("the 'Basic Auth' example is opened")
    public void openBasicAuthExample() {
        getDriver().get("https://the-internet.herokuapp.com/basic_auth");

        System.out.println("Opened URL: " + getDriver().getCurrentUrl());
        System.out.println("Title: " + getDriver().getTitle());
    }

    // Waits for and verifies the authentication confirmation message.
    @Then("Congratulations should be displayed")
    public void verifyCongratulationsMessage() {

        WebDriverWait wait = new WebDriverWait(
                getDriver(), Duration.ofSeconds(10));

        boolean messageDisplayed = wait.until(driver ->
                driver.findElement(By.tagName("body"))
                        .getText()
                        .contains("Congratulations"));

        assertTrue(messageDisplayed,
                "Congratulations message was not displayed.");
    }
}
