package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicAncestorsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicChildrenFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicLinkedWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicUserPreferencesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicDescendantCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicDescendantWeightsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicHealthStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLinkedWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedEpicFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeframeBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedEpicFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBoardEpicSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"ancestors\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"author\":{\"active\": true}" + ","
            + "\"awardEmoji\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"blocked\":true" + "," + "\"blockedByCount\":1" + ","
            + "\"blockedByEpics\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"blockingCount\":1" + ","
            + "\"children\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"color\":\"x\"" + ","
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"confidential\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"currentUserTodos\":{\"nodes\": [{\"action\": \"assigned\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"defaultProjectForIssueCreation\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"descendantCounts\":{\"closedEpics\": 1}" + ","
            + "\"descendantWeightSum\":{\"closedIssuesTotal\": \"1\"}" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"downvotes\":1" + "," + "\"dueDate\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"dueDateFixed\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"dueDateFromInheritedSource\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"dueDateFromMilestones\":\"2024-05-01T10:15:30Z\"" + "," + "\"dueDateIsFixed\":true" + ","
            + "\"events\":{\"nodes\": [{\"action\": \"CREATED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"hasChildren\":true" + ","
            + "\"hasChildrenWithinTimeframe\":true" + "," + "\"hasIssues\":true" + "," + "\"hasParent\":true" + ","
            + "\"healthStatus\":{\"issuesAtRisk\": 1}" + "," + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + ","
            + "\"issues\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"labels\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"linkedWorkItems\":{\"nodes\": [{\"linkCreatedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"parent\":{\"blocked\": true}" + ","
            + "\"participants\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"reference\":\"x\"" + "," + "\"relationPath\":\"x\"" + "," + "\"relativePosition\":1" + ","
            + "\"startDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"startDateFixed\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"startDateFromInheritedSource\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"startDateFromMilestones\":\"2024-05-01T10:15:30Z\"" + "," + "\"startDateIsFixed\":true" + ","
            + "\"state\":\"all\"" + "," + "\"subscribed\":true" + "," + "\"textColor\":\"x\"" + "," + "\"title\":\"x\""
            + "," + "\"titleHtml\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"upvotes\":1" + ","
            + "\"userDiscussionsCount\":1" + "," + "\"userNotesCount\":1" + ","
            + "\"userPermissions\":{\"adminEpic\": true}" + "," + "\"userPreferences\":{\"collapsed\": true}" + ","
            + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "," + "\"workItemId\":\"x\"" + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabBoardEpicSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ancestors(
                Paging.first(1),
                GitLabBoardEpicAncestorsFilterBuilder.builder()
                        .timeframe(GitLabTimeframeBuilder.builder()
                                .start(LocalDate.of(2024, 5, 1))
                                .end(LocalDate.of(2024, 5, 1))
                                .build())
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .iid("x")
                        .iids(List.of("x"))
                        .state(GitLabEpicState.ALL)
                        .sort(GitLabEpicSort.START_DATE_DESC)
                        .authorUsername("x")
                        .labelName(List.of("x"))
                        .milestoneTitle("x")
                        .iidStartsWith("x")
                        .includeAncestorGroups(true)
                        .includeDescendantGroups(true)
                        .confidential(true)
                        .myReactionEmoji("x")
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                                .build()))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .not(GitLabNegatedEpicFilterInputBuilder.builder().build())
                        .or(GitLabUnionedEpicFilterInputBuilder.builder().build())
                        .topLevelHierarchyOnly(true)
                        .build(),
                GitLabEpicSelector::blocked));
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.awardEmoji(Paging.first(1), GitLabAwardEmojiSelector::description));
        values.add(selector.blocked());
        values.add(selector.blockedByCount());
        values.add(selector.blockedByEpics(Paging.first(1), GitLabEpicSelector::blocked));
        values.add(selector.blockingCount());
        values.add(selector.children(
                Paging.first(1),
                GitLabBoardEpicChildrenFilterBuilder.builder()
                        .timeframe(GitLabTimeframeBuilder.builder()
                                .start(LocalDate.of(2024, 5, 1))
                                .end(LocalDate.of(2024, 5, 1))
                                .build())
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .iid("x")
                        .iids(List.of("x"))
                        .state(GitLabEpicState.ALL)
                        .sort(GitLabEpicSort.START_DATE_DESC)
                        .authorUsername("x")
                        .labelName(List.of("x"))
                        .milestoneTitle("x")
                        .iidStartsWith("x")
                        .includeAncestorGroups(true)
                        .includeDescendantGroups(true)
                        .confidential(true)
                        .myReactionEmoji("x")
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                                .build()))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .not(GitLabNegatedEpicFilterInputBuilder.builder().build())
                        .or(GitLabUnionedEpicFilterInputBuilder.builder().build())
                        .topLevelHierarchyOnly(true)
                        .build(),
                GitLabEpicSelector::blocked));
        values.add(selector.closedAt());
        values.add(selector.color());
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.confidential());
        values.add(selector.createdAt());
        values.add(selector.currentUserTodos(
                Paging.first(1),
                GitLabBoardEpicCurrentUserTodosFilterBuilder.builder()
                        .state(GitLabTodoStateEnum.PENDING)
                        .noteId("x")
                        .build(),
                GitLabTodoSelector::action));
        values.add(selector.defaultProjectForIssueCreation(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.descendantCounts(GitLabEpicDescendantCountSelector::closedEpics));
        values.add(selector.descendantWeightSum(GitLabEpicDescendantWeightsSelector::closedIssuesTotal));
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.downvotes());
        values.add(selector.dueDate());
        values.add(selector.dueDateFixed());
        values.add(selector.dueDateFromInheritedSource());
        values.add(selector.dueDateFromMilestones());
        values.add(selector.dueDateIsFixed());
        values.add(selector.events(Paging.first(1), GitLabEventSelector::action));
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.hasChildren());
        values.add(selector.hasChildrenWithinTimeframe());
        values.add(selector.hasIssues());
        values.add(selector.hasParent());
        values.add(selector.healthStatus(GitLabEpicHealthStatusSelector::issuesAtRisk));
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.issues(Paging.first(1), GitLabEpicIssueSelector::blocked));
        values.add(selector.labels(Paging.first(1), GitLabLabelSelector::archived));
        values.add(selector.linkedWorkItems(
                Paging.first(1),
                GitLabBoardEpicLinkedWorkItemsFilterBuilder.builder()
                        .filter(GitLabWorkItemRelatedLinkType.RELATED)
                        .build(),
                GitLabLinkedWorkItemTypeSelector::linkCreatedAt));
        values.add(selector.name());
        values.add(selector.notes(
                Paging.first(1),
                GitLabBoardEpicNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.parent(GitLabEpicSelector::blocked));
        values.add(selector.participants(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.reference(
                GitLabBoardEpicReferenceFilterBuilder.builder().full(true).build()));
        values.add(selector.relationPath());
        values.add(selector.relativePosition());
        values.add(selector.startDate());
        values.add(selector.startDateFixed());
        values.add(selector.startDateFromInheritedSource());
        values.add(selector.startDateFromMilestones());
        values.add(selector.startDateIsFixed());
        values.add(selector.state());
        values.add(selector.subscribed());
        values.add(selector.textColor());
        values.add(selector.title());
        values.add(selector.titleHtml());
        values.add(selector.updatedAt());
        values.add(selector.upvotes());
        values.add(selector.userDiscussionsCount());
        values.add(selector.userNotesCount());
        values.add(selector.userPermissions(GitLabEpicPermissionsSelector::adminEpic));
        values.add(selector.userPreferences(GitLabBoardEpicUserPreferencesSelector::collapsed));
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.workItemId());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabBoardEpicSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ancestors(Paging.first(1), GitLabEpicSelector::blocked));
        values.add(selector.children(Paging.first(1), GitLabEpicSelector::blocked));
        values.add(selector.currentUserTodos(Paging.first(1), GitLabTodoSelector::action));
        values.add(selector.linkedWorkItems(Paging.first(1), GitLabLinkedWorkItemTypeSelector::linkCreatedAt));
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        values.add(selector.reference());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBoardEpicSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBoardEpicSelectorImpl::new, GitLabBoardEpicSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        1,
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        1.5,
                        1,
                        BigInteger.ONE,
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        new Connection<>(List.of(GitLabEventAction.CREATED), false, null),
                        "x",
                        true,
                        true,
                        true,
                        true,
                        1,
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        GitLabEpicState.ALL,
                        true,
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        1,
                        1,
                        true,
                        true,
                        "x",
                        "x",
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabBoardEpicSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBoardEpicSelectorImpl::new, GitLabBoardEpicSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        "x");
    }
}
