package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBurnupChartDailyTotalsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationCadenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationReportFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIterationSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + "," + "\"dueDate\":\"2024-05-01T10:15:30Z\""
            + "," + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + ","
            + "\"iterationCadence\":{\"active\": true}" + ","
            + "\"report\":{\"burnupTimeSeries\": [{\"completedCount\": 1}]}" + "," + "\"scopedPath\":\"x\"" + ","
            + "\"scopedUrl\":\"x\"" + "," + "\"sequence\":1" + "," + "\"startDate\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"state\":\"upcoming\"" + "," + "\"title\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabIterationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.dueDate());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.iterationCadence(GitLabIterationCadenceSelector::active));
        values.add(selector.report(
                GitLabIterationReportFilterBuilder.builder().fullPath("x").build(),
                child -> child.burnupTimeSeries(GitLabBurnupChartDailyTotalsSelector::completedCount)));
        values.add(selector.scopedPath());
        values.add(selector.scopedUrl());
        values.add(selector.sequence());
        values.add(selector.startDate());
        values.add(selector.state());
        values.add(selector.title());
        values.add(selector.updatedAt());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabIterationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.report(child -> child.burnupTimeSeries(GitLabBurnupChartDailyTotalsSelector::completedCount)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIterationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabIterationSelectorImpl::new, GitLabIterationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        true,
                        List.of(1),
                        "x",
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabIterationState.UPCOMING,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabIterationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabIterationSelectorImpl::new, GitLabIterationSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(1));
    }
}
