package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowScheduleTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerLastRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerRunStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSessionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsWorkflowSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowTriggerTypeSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String TEXT = "text";

    private static final String RESPONSE = "{" + "\"active\":true" + ","
            + "\"aiCatalogItemConsumer\":{\"consumerKind\": \"DIRECT\"}" + "," + "\"configPath\":\"x\"" + ","
            + "\"configUrl\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\""
            + "," + "\"eventTypes\":[1]" + "," + "\"filter\":\"text\"" + ","
            + "\"flowSchedules\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"goals\":\"text\"" + "," + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"lastRun\":{\"error\": \"x\"}" + "," + "\"precondition\":\"text\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"readyMergeRequestsOnFinish\":true" + ","
            + "\"runStats\":{\"failedRuns\": 1}" + "," + "\"runningCount\":1" + ","
            + "\"sessions\":{\"nodes\": [{\"agentName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"statusOnFinish\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowTriggerTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.aiCatalogItemConsumer(GitLabAiCatalogItemConsumerSelector::consumerKind));
        values.add(selector.configPath());
        values.add(selector.configUrl());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.eventTypes());
        values.add(selector.filter());
        values.add(selector.flowSchedules(Paging.first(1), GitLabAiFlowScheduleTypeSelector::active));
        values.add(selector.goals());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.lastRun(GitLabAiFlowTriggerLastRunSelector::error));
        values.add(selector.precondition());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.readyMergeRequestsOnFinish());
        values.add(selector.runStats(GitLabAiFlowTriggerRunStatsSelector::failedRuns));
        values.add(selector.runningCount());
        values.add(selector.sessions(
                Paging.first(1),
                GitLabAiFlowTriggerTypeSessionsFilterBuilder.builder()
                        .statuses(List.of(GitLabDuoWorkflowStatus.CREATED))
                        .search("x")
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sort(GitLabDuoWorkflowsWorkflowSort.STATUS_ASC)
                        .build(),
                GitLabDuoWorkflowSelector::agentName));
        values.add(selector.statusOnFinish());
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAiFlowTriggerTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.sessions(Paging.first(1), GitLabDuoWorkflowSelector::agentName));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowTriggerTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowTriggerTypeSelectorImpl::new,
                GitLabAiFlowTriggerTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        GitLabAiCatalogItemConsumerKind.DIRECT,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        List.of(1),
                        GitLabJson.of(TEXT),
                        new Connection<>(List.of(true), false, null),
                        GitLabJson.of(TEXT),
                        "x",
                        "x",
                        "x",
                        GitLabJson.of(TEXT),
                        1.5,
                        true,
                        1,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAiFlowTriggerTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowTriggerTypeSelectorImpl::new,
                GitLabAiFlowTriggerTypeSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
