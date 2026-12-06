package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabStandardsAdherenceChecksStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"checksCompleted\":1" + ","
            + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"totalChecks\":1" + "}";

    private static List<Object> readWithArguments(final GitLabStandardsAdherenceChecksStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checksCompleted());
        values.add(selector.startedAt());
        values.add(selector.totalChecks());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabStandardsAdherenceChecksStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabStandardsAdherenceChecksStatusSelectorImpl::new,
                GitLabStandardsAdherenceChecksStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, Instant.parse("2024-05-01T10:15:30Z"), 1);
    }
}
