package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyScanFindingViolationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"location\":\"text\"" + "," + "\"name\":\"x\"" + ","
            + "\"path\":\"x\"" + "," + "\"reportType\":\"SAST\"" + "," + "\"severity\":\"INFO\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyScanFindingViolationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.location());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.reportType());
        values.add(selector.severity());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyScanFindingViolationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyScanFindingViolationSelectorImpl::new,
                GitLabPolicyScanFindingViolationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of("text"),
                        "x",
                        "x",
                        GitLabVulnerabilityReportType.SAST,
                        GitLabVulnerabilitySeverity.INFO);
    }
}
