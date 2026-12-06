package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabQueueingHistoryTimeSeriesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"p50\":1.5" + "," + "\"p75\":1.5" + "," + "\"p90\":1.5" + ","
            + "\"p95\":1.5" + "," + "\"p99\":1.5" + "," + "\"time\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabQueueingHistoryTimeSeriesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.p50());
        values.add(selector.p75());
        values.add(selector.p90());
        values.add(selector.p95());
        values.add(selector.p99());
        values.add(selector.time());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabQueueingHistoryTimeSeriesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabQueueingHistoryTimeSeriesSelectorImpl::new,
                GitLabQueueingHistoryTimeSeriesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, 1.5, 1.5, 1.5, Instant.parse("2024-05-01T10:15:30Z"));
    }
}
