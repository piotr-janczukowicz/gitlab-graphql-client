package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabObservabilityMetricSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"issue\":{\"blocked\": true}" + "," + "\"name\":\"x\"" + "," + "\"type\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabObservabilityMetricSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.name());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabObservabilityMetricSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabObservabilityMetricSelectorImpl::new,
                GitLabObservabilityMetricSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x");
    }
}
