package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementDomainFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsContactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionCopyState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueAlertManagementAlertsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueLinkedWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationPolicyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueEscalationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLinkedWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMetricImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionCommandSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTaskCompletionStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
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
class GitLabEpicIssueSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"alertManagementAlert\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + ","
            + "\"alertManagementAlerts\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"assignees\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"author\":{\"active\": true}" + "," + "\"availableQuickActions\":[{\"aliases\": [\"x\"]}]" + ","
            + "\"blocked\":true" + "," + "\"blockedByCount\":1" + ","
            + "\"blockedByIssues\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"blockingCount\":1" + "," + "\"closedAsDuplicateOf\":{\"blocked\": true}" + ","
            + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"confidential\":true" + "," + "\"createNoteEmail\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"currentUserTodos\":{\"nodes\": [{\"action\": \"assigned\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"customerRelationsContacts\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + ","
            + "\"designCollection\":{\"copyState\": \"READY\"}" + "," + "\"discussionLocked\":true" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"downvotes\":1" + "," + "\"dueDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"emailsDisabled\":true"
            + "," + "\"emailsEnabled\":true" + "," + "\"epic\":{\"blocked\": true}" + "," + "\"epicIssueId\":\"x\""
            + "," + "\"escalationPolicy\":{\"description\": \"x\"}" + "," + "\"escalationStatus\":\"TRIGGERED\"" + ","
            + "\"externalAuthor\":\"x\"" + "," + "\"hasEpic\":true" + "," + "\"hasParent\":true" + ","
            + "\"healthStatus\":\"onTrack\"" + "," + "\"hidden\":true" + "," + "\"humanTimeEstimate\":\"x\"" + ","
            + "\"humanTotalTimeSpent\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + ","
            + "\"issuableResourceLinks\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"iteration\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"labels\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"linkedWorkItems\":{\"nodes\": [{\"linkCreatedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lockVersion\":1" + "," + "\"mergeRequestsCount\":1" + ","
            + "\"metricImages\":[{\"fileName\": \"x\"}]" + ","
            + "\"milestone\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"moved\":true" + ","
            + "\"movedTo\":{\"blocked\": true}" + "," + "\"name\":\"x\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"participants\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectId\":1" + "," + "\"reference\":\"x\"" + ","
            + "\"relatedMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"relatedVulnerabilities\":{\"nodes\": [{\"aiExplanationAvailable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"relationPath\":\"x\"" + "," + "\"relativePosition\":1" + "," + "\"severity\":\"UNKNOWN\"" + ","
            + "\"slaDueAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"startDate\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"state\":\"opened\"" + "," + "\"status\":{\"category\": \"TRIAGE\"}" + ","
            + "\"statusPagePublishedIncident\":true" + "," + "\"subscribed\":true" + ","
            + "\"taskCompletionStatus\":{\"completedCount\": 1}" + "," + "\"timeEstimate\":1" + ","
            + "\"timelogs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"title\":\"x\"" + "," + "\"titleHtml\":\"x\"" + "," + "\"totalTimeSpent\":1" + ","
            + "\"type\":\"ISSUE\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"updatedBy\":{\"active\": true}" + "," + "\"upvotes\":1" + "," + "\"userDiscussionsCount\":1" + ","
            + "\"userNotesCount\":1" + "," + "\"userPermissions\":{\"adminIssue\": true}" + "," + "\"webPath\":\"x\""
            + "," + "\"webUrl\":\"x\"" + "," + "\"weight\":1" + "," + "\"workItemType\":{\"archived\": true}" + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabEpicIssueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.alertManagementAlert(GitLabAlertManagementAlertSelector::createdAt));
        values.add(selector.alertManagementAlerts(
                Paging.first(1),
                GitLabEpicIssueAlertManagementAlertsFilterBuilder.builder()
                        .iid("x")
                        .statuses(List.of(GitLabAlertManagementStatus.TRIGGERED))
                        .sort(GitLabAlertManagementAlertSort.STARTED_AT_ASC)
                        .domain(GitLabAlertManagementDomainFilter.OPERATIONS)
                        .search("x")
                        .assigneeUsername("x")
                        .build(),
                GitLabAlertManagementAlertSelector::createdAt));
        values.add(selector.assignees(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.availableQuickActions(GitLabQuickActionCommandSelector::aliases));
        values.add(selector.blocked());
        values.add(selector.blockedByCount());
        values.add(selector.blockedByIssues(Paging.first(1), GitLabIssueSelector::blocked));
        values.add(selector.blockingCount());
        values.add(selector.closedAsDuplicateOf(GitLabIssueSelector::blocked));
        values.add(selector.closedAt());
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.confidential());
        values.add(selector.createNoteEmail());
        values.add(selector.createdAt());
        values.add(selector.currentUserTodos(
                Paging.first(1),
                GitLabEpicIssueCurrentUserTodosFilterBuilder.builder()
                        .state(GitLabTodoStateEnum.PENDING)
                        .noteId("x")
                        .build(),
                GitLabTodoSelector::action));
        values.add(selector.customerRelationsContacts(Paging.first(1), GitLabCustomerRelationsContactSelector::active));
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.designCollection(GitLabDesignCollectionSelector::copyState));
        values.add(selector.discussionLocked());
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.downvotes());
        values.add(selector.dueDate());
        values.add(selector.emailsDisabled());
        values.add(selector.emailsEnabled());
        values.add(selector.epic(GitLabEpicSelector::blocked));
        values.add(selector.epicIssueId());
        values.add(selector.escalationPolicy(GitLabEscalationPolicyTypeSelector::description));
        values.add(selector.escalationStatus());
        values.add(selector.externalAuthor());
        values.add(selector.hasEpic());
        values.add(selector.hasParent());
        values.add(selector.healthStatus());
        values.add(selector.hidden());
        values.add(selector.humanTimeEstimate());
        values.add(selector.humanTotalTimeSpent());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.issuableResourceLinks("x", Paging.first(1), GitLabIssuableResourceLinkSelector::id));
        values.add(selector.iteration(GitLabIterationSelector::createdAt));
        values.add(selector.labels(Paging.first(1), GitLabLabelSelector::archived));
        values.add(selector.linkedWorkItems(
                Paging.first(1),
                GitLabEpicIssueLinkedWorkItemsFilterBuilder.builder()
                        .filter(GitLabWorkItemRelatedLinkType.RELATED)
                        .build(),
                GitLabLinkedWorkItemTypeSelector::linkCreatedAt));
        values.add(selector.lockVersion());
        values.add(selector.mergeRequestsCount());
        values.add(selector.metricImages(GitLabMetricImageSelector::fileName));
        values.add(selector.milestone(GitLabMilestoneSelector::createdAt));
        values.add(selector.moved());
        values.add(selector.movedTo(GitLabIssueSelector::blocked));
        values.add(selector.name());
        values.add(selector.notes(
                Paging.first(1),
                GitLabEpicIssueNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.participants(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.projectId());
        values.add(selector.reference(
                GitLabEpicIssueReferenceFilterBuilder.builder().full(true).build()));
        values.add(selector.relatedMergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(
                selector.relatedVulnerabilities(Paging.first(1), GitLabVulnerabilitySelector::aiExplanationAvailable));
        values.add(selector.relationPath());
        values.add(selector.relativePosition());
        values.add(selector.severity());
        values.add(selector.slaDueAt());
        values.add(selector.startDate());
        values.add(selector.state());
        values.add(selector.status(GitLabWorkItemStatusSelector::category));
        values.add(selector.statusPagePublishedIncident());
        values.add(selector.subscribed());
        values.add(selector.taskCompletionStatus(GitLabTaskCompletionStatusSelector::completedCount));
        values.add(selector.timeEstimate());
        values.add(selector.timelogs(Paging.first(1), GitLabTimelogSelector::id));
        values.add(selector.title());
        values.add(selector.titleHtml());
        values.add(selector.totalTimeSpent());
        values.add(selector.type());
        values.add(selector.updatedAt());
        values.add(selector.updatedBy(GitLabUserCoreSelector::active));
        values.add(selector.upvotes());
        values.add(selector.userDiscussionsCount());
        values.add(selector.userNotesCount());
        values.add(selector.userPermissions(GitLabIssuePermissionsSelector::adminIssue));
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.weight());
        values.add(selector.workItemType(GitLabWorkItemTypeSelector::archived));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabEpicIssueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.alertManagementAlerts(Paging.first(1), GitLabAlertManagementAlertSelector::createdAt));
        values.add(selector.currentUserTodos(Paging.first(1), GitLabTodoSelector::action));
        values.add(selector.linkedWorkItems(Paging.first(1), GitLabLinkedWorkItemTypeSelector::linkCreatedAt));
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        values.add(selector.reference());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEpicIssueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEpicIssueSelectorImpl::new, GitLabEpicIssueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        List.of(List.of("x")),
                        true,
                        1,
                        new Connection<>(List.of(true), false, null),
                        1,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(true), false, null),
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        GitLabDesignCollectionCopyState.READY,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        true,
                        "x",
                        "x",
                        GitLabIssueEscalationStatus.TRIGGERED,
                        "x",
                        true,
                        true,
                        GitLabHealthStatus.ON_TRACK,
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        1,
                        List.of("x"),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        "x",
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        1,
                        GitLabIssuableSeverity.UNKNOWN,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabIssueState.OPENED,
                        GitLabWorkItemStatusCategoryEnum.TRIAGE,
                        true,
                        true,
                        1,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        1,
                        GitLabIssueType.ISSUE,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        1,
                        1,
                        true,
                        "x",
                        "x",
                        1,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabEpicIssueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEpicIssueSelectorImpl::new, GitLabEpicIssueSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        "x");
    }
}
