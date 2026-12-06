package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAgentPlatformSessionsAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"completionRate\":1.5" + ","
            + "\"dimensions\":{\"createdEventAt\": \"2024-05-01\"}" + "," + "\"duration\":{\"max\": 1}" + ","
            + "\"durationQuantile\":1.5" + "," + "\"featuresCount\":1" + "," + "\"finishedCount\":1" + ","
            + "\"meanDuration\":1.5" + "," + "\"totalCount\":1" + "," + "\"usersCount\":1" + "}";

    private static List<Object> readWithArguments(
            final GitLabAgentPlatformSessionsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.completionRate());
        values.add(
                selector.dimensions(GitLabAgentPlatformSessionsAggregationResponseDimensionsSelector::createdEventAt));
        values.add(selector.duration(GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelector::max));
        values.add(selector.durationQuantile(
                GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder.builder()
                        .quantile(1.5)
                        .build()));
        values.add(selector.featuresCount());
        values.add(selector.finishedCount());
        values.add(selector.meanDuration());
        values.add(selector.totalCount());
        values.add(selector.usersCount());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabAgentPlatformSessionsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.durationQuantile());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformSessionsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentPlatformSessionsAggregationResponseSelectorImpl::new,
                GitLabAgentPlatformSessionsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, LocalDate.of(2024, 5, 1), 1, 1.5, 1, 1, 1.5, 1, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformSessionsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentPlatformSessionsAggregationResponseSelectorImpl::new,
                GitLabAgentPlatformSessionsAggregationResponseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1.5);
    }
}
