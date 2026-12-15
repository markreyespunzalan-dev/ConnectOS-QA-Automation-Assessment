
package io.cucumber.glue.tables;

import io.cucumber.java.en.Then;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DataTables extends Context {

    private io.cucumber.pages.tables.DataTables dataTables;

    public DataTables(Manager manager) {
        super(manager);
        dataTables = new io.cucumber.pages.tables.DataTables(getDriver());
    }

    // Verifies the four expected records in Example 1.
    @Then("the expected 4 table records are displayed")
    public void verifyExpectedTableRecords() {

        // Gets all rows from Example 1.
        List<WebElement> rows = dataTables.getRows();

        // Checks that the table contains exactly four records.
        assertEquals(4, rows.size(),
                "Example 1 should display exactly 4 records.");

        // Stores the expected values for each record.
        String[][] expectedRecords = {
                {"Smith", "John", "jsmith@gmail.com", "$50.00", "http://www.jsmith.com"},
                {"Bach", "Frank", "fbach@yahoo.com", "$51.00", "http://www.frank.com"},
                {"Doe", "Jason", "jdoe@hotmail.com", "$100.00", "http://www.jdoe.com"},
                {"Conway", "Tim", "tconway@earthlink.net", "$50.00", "http://www.timconway.com"}
        };

        // Compares the actual table values with the expected records.
        for (int i = 0; i < rows.size(); i++) {

            List<WebElement> cells =
                    rows.get(i).findElements(By.tagName("td"));

            for (int j = 0; j < expectedRecords[i].length; j++) {
                assertEquals(expectedRecords[i][j],
                        cells.get(j).getText().trim(),
                        "Mismatch in row " + (i + 1)
                                + ", column " + (j + 1));
            }
        }

        System.out.println("All 4 expected table records were validated.");
    }
}
