package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVulnerabilitiesPerSeveritySelectorImplTest {

    private static final String RESPONSE = "{" + "\"critical\":{\"count\": 1}" + "," + "\"high\":{\"count\": 1}" + ","
            + "\"info\":{\"count\": 1}" + "," + "\"low\":{\"count\": 1}" + "," + "\"medium\":{\"count\": 1}" + ","
            + "\"unknown\":{\"count\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabVulnerabilitiesPerSeveritySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.critical(GitLabVulnerabilitySeverityCountSelector::count));
        values.add(selector.high(GitLabVulnerabilitySeverityCountSelector::count));
        values.add(selector.info(GitLabVulnerabilitySeverityCountSelector::count));
        values.add(selector.low(GitLabVulnerabilitySeverityCountSelector::count));
        values.add(selector.medium(GitLabVulnerabilitySeverityCountSelector::count));
        values.add(selector.unknown(GitLabVulnerabilitySeverityCountSelector::count));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabVulnerabilitiesPerSeveritySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabVulnerabilitiesPerSeveritySelectorImpl::new,
                GitLabVulnerabilitiesPerSeveritySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, 1);
    }
}
