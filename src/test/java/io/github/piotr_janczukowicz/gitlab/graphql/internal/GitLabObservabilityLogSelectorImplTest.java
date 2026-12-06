package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabObservabilityLogSelectorImplTest {

    private static final String RESPONSE = "{" + "\"fingerprint\":\"x\"" + "," + "\"issue\":{\"blocked\": true}" + ","
            + "\"serviceName\":\"x\"" + "," + "\"severityNumber\":1" + "," + "\"timestamp\":\"2024-05-01T10:15:30Z\""
            + "," + "\"traceIdentifier\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabObservabilityLogSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fingerprint());
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.serviceName());
        values.add(selector.severityNumber());
        values.add(selector.timestamp());
        values.add(selector.traceIdentifier());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabObservabilityLogSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabObservabilityLogSelectorImpl::new,
                GitLabObservabilityLogSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", 1, Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
