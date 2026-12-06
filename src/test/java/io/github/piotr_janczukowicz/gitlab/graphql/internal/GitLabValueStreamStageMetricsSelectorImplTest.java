package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsDateMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageItemsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageMetricsItemsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabValueStreamStageMetricsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"average\":{\"identifier\": \"x\"}" + "," + "\"count\":{\"identifier\": \"x\"}" + ","
                    + "\"items\":{\"nodes\": [{\"duration\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"median\":{\"identifier\": \"x\"}" + ","
                    + "\"series\":{\"averageDurations\": [{\"date\": \"2024-05-01\"}]}" + "}";

    private static List<Object> readWithArguments(final GitLabValueStreamStageMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.average(GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.count(GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.items(
                Paging.first(1),
                GitLabValueStreamStageMetricsItemsFilterBuilder.builder()
                        .sort(GitLabValueStreamStageItemSort.DURATION_ASC)
                        .build(),
                GitLabValueStreamStageItemsSelector::duration));
        values.add(selector.median(GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(
                selector.series(child -> child.averageDurations(GitLabValueStreamAnalyticsDateMetricSelector::date)));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabValueStreamStageMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.items(Paging.first(1), GitLabValueStreamStageItemsSelector::duration));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabValueStreamStageMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabValueStreamStageMetricsSelectorImpl::new,
                GitLabValueStreamStageMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", "x", new Connection<>(List.of("x"), false, null), "x", List.of(LocalDate.of(2024, 5, 1)));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabValueStreamStageMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabValueStreamStageMetricsSelectorImpl::new,
                GitLabValueStreamStageMetricsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
