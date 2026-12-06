package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBurnupChartDailyTotalsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneReportFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMilestoneSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"description\":\"x\"" + "," + "\"dueDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"expired\":true" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"groupMilestone\":true" + "," + "\"id\":\"x\"" + ","
            + "\"iid\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"projectMilestone\":true" + ","
            + "\"releases\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"report\":{\"burnupTimeSeries\": [{\"completedCount\": 1}]}" + ","
            + "\"startDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"state\":\"active\"" + ","
            + "\"stats\":{\"closedIssuesCount\": 1}" + "," + "\"subgroupMilestone\":true" + "," + "\"title\":\"x\""
            + "," + "\"upcoming\":true" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"webPath\":\"x\""
            + "}";

    private static List<Object> readWithArguments(final GitLabMilestoneSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.dueDate());
        values.add(selector.expired());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.groupMilestone());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.projectMilestone());
        values.add(selector.releases(Paging.first(1), GitLabReleaseSelector::createdAt));
        values.add(selector.report(
                GitLabMilestoneReportFilterBuilder.builder().fullPath("x").build(),
                child -> child.burnupTimeSeries(GitLabBurnupChartDailyTotalsSelector::completedCount)));
        values.add(selector.startDate());
        values.add(selector.state());
        values.add(selector.stats(GitLabMilestoneStatsSelector::closedIssuesCount));
        values.add(selector.subgroupMilestone());
        values.add(selector.title());
        values.add(selector.upcoming());
        values.add(selector.updatedAt());
        values.add(selector.webPath());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMilestoneSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.report(child -> child.burnupTimeSeries(GitLabBurnupChartDailyTotalsSelector::completedCount)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMilestoneSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMilestoneSelectorImpl::new, GitLabMilestoneSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        true,
                        "x",
                        "x",
                        1.5,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of(1),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabMilestoneStateEnum.ACTIVE,
                        1,
                        true,
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMilestoneSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMilestoneSelectorImpl::new, GitLabMilestoneSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(1));
    }
}
