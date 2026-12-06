package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoToolCallsAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dimensions\":{\"event\": \"x\"}" + ","
            + "\"readOnlySessionsCount\":1" + "," + "\"sessionsCount\":1" + "," + "\"successRate\":1.5" + ","
            + "\"totalCount\":1" + "," + "\"usersCount\":1" + "," + "\"writeSessionsCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDuoToolCallsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dimensions(GitLabDuoToolCallsAggregationResponseDimensionsSelector::event));
        values.add(selector.readOnlySessionsCount());
        values.add(selector.sessionsCount());
        values.add(selector.successRate());
        values.add(selector.totalCount());
        values.add(selector.usersCount());
        values.add(selector.writeSessionsCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoToolCallsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoToolCallsAggregationResponseSelectorImpl::new,
                GitLabDuoToolCallsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, 1, 1.5, 1, 1, 1);
    }
}
