package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabObservabilityTraceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"issue\":{\"blocked\": true}" + "," + "\"traceIdentifier\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabObservabilityTraceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.traceIdentifier());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabObservabilityTraceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabObservabilityTraceSelectorImpl::new,
                GitLabObservabilityTraceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x");
    }
}
