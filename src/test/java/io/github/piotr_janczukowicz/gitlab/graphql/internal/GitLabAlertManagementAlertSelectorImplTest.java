package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrometheusAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoTargetEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAlertManagementAlertSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"assignees\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"details\":\"text\"" + "," + "\"detailsUrl\":\"x\"" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"endedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"environment\":{\"autoDeleteAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"eventCount\":1" + ","
            + "\"hosts\":[\"x\"]" + "," + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + "," + "\"issue\":{\"blocked\": true}"
            + "," + "\"issueIid\":\"x\"" + "," + "\"metricsDashboardUrl\":\"x\"" + "," + "\"monitoringTool\":\"x\""
            + "," + "\"name\":\"x\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"prometheusAlert\":{\"humanizedText\": \"x\"}" + "," + "\"runbook\":\"x\"" + ","
            + "\"service\":\"x\"" + "," + "\"severity\":\"CRITICAL\"" + "," + "\"startedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"status\":\"TRIGGERED\"" + "," + "\"title\":\"x\"" + ","
            + "\"todos\":{\"nodes\": [{\"action\": \"assigned\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAlertManagementAlertSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignees(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.details());
        values.add(selector.detailsUrl());
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.endedAt());
        values.add(selector.environment(GitLabEnvironmentSelector::autoDeleteAt));
        values.add(selector.eventCount());
        values.add(selector.hosts());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.issueIid());
        values.add(selector.metricsDashboardUrl());
        values.add(selector.monitoringTool());
        values.add(selector.name());
        values.add(selector.notes(
                Paging.first(1),
                GitLabAlertManagementAlertNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.prometheusAlert(GitLabPrometheusAlertSelector::humanizedText));
        values.add(selector.runbook());
        values.add(selector.service());
        values.add(selector.severity());
        values.add(selector.startedAt());
        values.add(selector.status());
        values.add(selector.title());
        values.add(selector.todos(
                Paging.first(1),
                GitLabAlertManagementAlertTodosFilterBuilder.builder()
                        .action(List.of(GitLabTodoActionEnum.ASSIGNED))
                        .authorId(List.of("x"))
                        .projectId(List.of("x"))
                        .groupId(List.of("x"))
                        .state(List.of(GitLabTodoStateEnum.PENDING))
                        .isSnoozed(true)
                        .type(List.of(GitLabTodoTargetEnum.COMMIT))
                        .sort(GitLabTodoSort.LABEL_PRIORITY_ASC)
                        .build(),
                GitLabTodoSelector::action));
        values.add(selector.updatedAt());
        values.add(selector.webUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAlertManagementAlertSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        values.add(selector.todos(Paging.first(1), GitLabTodoSelector::action));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAlertManagementAlertSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAlertManagementAlertSelectorImpl::new,
                GitLabAlertManagementAlertSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        GitLabJson.of("text"),
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        List.of("x"),
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        "x",
                        "x",
                        "x",
                        GitLabAlertManagementSeverity.CRITICAL,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabAlertManagementStatus.TRIGGERED,
                        "x",
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAlertManagementAlertSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAlertManagementAlertSelectorImpl::new,
                GitLabAlertManagementAlertSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null));
    }
}
