package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAggregationStatusSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"enabled\":true" + "," + "\"estimatedNextUpdateAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"lastUpdateAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabAggregationStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enabled());
        values.add(selector.estimatedNextUpdateAt());
        values.add(selector.lastUpdateAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAggregationStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAggregationStatusSelectorImpl::new,
                GitLabAggregationStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, Instant.parse("2024-05-01T10:15:30Z"), Instant.parse("2024-05-01T10:15:30Z"));
    }
}
