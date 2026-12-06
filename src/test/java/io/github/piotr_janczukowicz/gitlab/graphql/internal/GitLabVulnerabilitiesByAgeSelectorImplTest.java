package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportTypeCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVulnerabilitiesByAgeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"byReportType\":[{\"count\": 1}]" + ","
            + "\"bySeverity\":[{\"count\": 1}]" + "," + "\"count\":1" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabVulnerabilitiesByAgeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.byReportType(GitLabVulnerabilityReportTypeCountSelector::count));
        values.add(selector.bySeverity(GitLabVulnerabilitySeverityCountSelector::count));
        values.add(selector.count());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabVulnerabilitiesByAgeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabVulnerabilitiesByAgeSelectorImpl::new,
                GitLabVulnerabilitiesByAgeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1), List.of(1), 1, "x");
    }
}
