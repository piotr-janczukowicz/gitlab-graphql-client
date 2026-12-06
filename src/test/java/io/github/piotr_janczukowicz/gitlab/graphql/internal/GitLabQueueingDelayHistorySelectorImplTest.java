package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueueingHistoryTimeSeriesSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabQueueingDelayHistorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"timeSeries\":[{\"p50\": 1.5}]" + "}";

    private static List<Object> readWithArguments(final GitLabQueueingDelayHistorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.timeSeries(GitLabQueueingHistoryTimeSeriesSelector::p50));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabQueueingDelayHistorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabQueueingDelayHistorySelectorImpl::new,
                GitLabQueueingDelayHistorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1.5));
    }
}
