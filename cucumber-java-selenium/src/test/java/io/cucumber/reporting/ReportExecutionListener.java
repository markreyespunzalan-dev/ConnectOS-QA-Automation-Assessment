
package io.cucumber.reporting;

import io.cucumber.plugin.EventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestRunFinished;

import java.nio.file.Path;

public class ReportExecutionListener implements EventListener {

    @Override
    public void setEventPublisher(EventPublisher publisher) {

        publisher.registerHandlerFor(
                TestRunFinished.class,
                event -> {
                    Path reportPath = CucumberReportGenerator.generateReport();

                    Path jsonFile = CucumberReportGenerator.copyJsonReport(reportPath);

                    CucumberReportGenerator.createHtmlReport(reportPath, jsonFile);
                }
        );
    }
}
