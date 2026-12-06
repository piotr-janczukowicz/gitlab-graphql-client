package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportScannerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailBaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationClusterImageScanningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComparedSecurityReportFindingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aiResolutionEnabled\":true" + ","
            + "\"autoSeverityOverride\":\"INFO\"" + "," + "\"description\":\"x\"" + ","
            + "\"details\":[{\"__typename\": \"VulnerabilityDetailBase\", \"description\": \"x\"}]" + ","
            + "\"foundByPipelineIid\":\"x\"" + "," + "\"identifiers\":[{\"externalId\": \"x\"}]" + ","
            + "\"location\":{\"__typename\": \"VulnerabilityLocationClusterImageScanning\", \"image\": \"x\"}" + ","
            + "\"matchesAutoDismissPolicy\":true" + "," + "\"scanner\":{\"externalId\": \"x\"}" + ","
            + "\"severity\":\"INFO\"" + "," + "\"state\":\"CONFIRMED\"" + "," + "\"title\":\"x\"" + ","
            + "\"unverified\":true" + "," + "\"uuid\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabComparedSecurityReportFindingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiResolutionEnabled());
        values.add(selector.autoSeverityOverride());
        values.add(selector.description());
        values.add(selector.details(child -> child.on(
                GitLabVulnerabilityDetailBaseSelector.class, GitLabVulnerabilityDetailBaseSelector::description)));
        values.add(selector.foundByPipelineIid());
        values.add(selector.identifiers(GitLabVulnerabilityIdentifierSelector::externalId));
        values.add(selector.location(child -> child.on(
                GitLabVulnerabilityLocationClusterImageScanningSelector.class,
                GitLabVulnerabilityLocationClusterImageScanningSelector::image)));
        values.add(selector.matchesAutoDismissPolicy());
        values.add(selector.scanner(GitLabComparedSecurityReportScannerSelector::externalId));
        values.add(selector.severity());
        values.add(selector.state());
        values.add(selector.title());
        values.add(selector.unverified());
        values.add(selector.uuid());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComparedSecurityReportFindingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComparedSecurityReportFindingSelectorImpl::new,
                GitLabComparedSecurityReportFindingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        GitLabVulnerabilitySeverity.INFO,
                        "x",
                        List.of("x"),
                        "x",
                        List.of("x"),
                        "x",
                        true,
                        "x",
                        GitLabVulnerabilitySeverity.INFO,
                        GitLabVulnerabilityState.CONFIRMED,
                        "x",
                        true,
                        "x");
    }
}
