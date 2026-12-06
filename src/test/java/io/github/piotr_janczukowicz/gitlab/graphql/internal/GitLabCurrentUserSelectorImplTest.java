package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUserMemorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAvailabilityEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAiUserMemoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAssignedMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAuthoredMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserContributedProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserCreditsUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserGroupCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserPersonalAccessTokensFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserProjectCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserRunnersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserSnippetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserStarredProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserTimelogsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserUserAchievementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkItemPreferencesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkspacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmojiSkinTone;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHierarchyFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIdeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSavedViewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsResolverNegatedParamsBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCommitEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedWorkItemFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPersonalAccessTokenSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRecentlyViewedItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseTagWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReviewerWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSavedReplySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoTargetEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedMergeRequestFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedWorkItemFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserContributionCalendarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserDuoStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserEventFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPreferencesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityScopesEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemParentWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelativeDateFiltersInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypesUserPreferenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCurrentUserSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String TEXT = "text";

    private static final String RESPONSE = "{"
            + "\"achievementCounts\":{\"nodes\": [{\"count\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"active\":true" + "," + "\"admin\":true" + "," + "\"aiUserMemory\":{\"content\": \"x\"}" + ","
            + "\"assignedMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"assigneeOrReviewerMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"authoredMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"avatarUrl\":\"x\"" + "," + "\"bio\":\"x\"" + "," + "\"bot\":true" + ","
            + "\"callouts\":{\"nodes\": [{\"dismissedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"codeSuggestionsContexts\":[\"x\"]" + "," + "\"commitEmail\":\"x\"" + ","
            + "\"compositeIdentityEnforced\":true" + ","
            + "\"contributedProjects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"contributionCalendar\":{\"timezone\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"creditsUsage\":{\"creditsUsed\": 1.5}" + "," + "\"customAttributes\":[{\"key\": \"x\"}]" + ","
            + "\"discord\":\"x\"" + "," + "\"duoChatAvailable\":true" + "," + "\"duoChatAvailableFeatures\":[\"x\"]"
            + "," + "\"duoClassicChatAvailable\":true" + "," + "\"duoCodeSuggestionsAvailable\":true" + ","
            + "\"duoStatus\":{\"disabled\": true}" + "," + "\"email\":\"x\"" + ","
            + "\"emails\":{\"nodes\": [{\"confirmedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"events\":{\"nodes\": [{\"action\": \"CREATED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"github\":\"x\"" + "," + "\"gitpodEnabled\":true" + ","
            + "\"groupCallouts\":{\"nodes\": [{\"dismissedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"groupCount\":1" + ","
            + "\"groupMemberships\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"groups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"human\":true" + "," + "\"id\":\"x\"" + "," + "\"ide\":{\"codeSuggestionsEnabled\": true}" + ","
            + "\"importSourceUsers\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"jobTitle\":\"x\"" + "," + "\"lastActivityOn\":\"2024-05-01\"" + "," + "\"linkedin\":\"x\"" + ","
            + "\"location\":\"x\"" + ","
            + "\"mergeRequestSavedViews\":{\"nodes\": [{\"filters\": \"text\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"namespaceCommitEmails\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"organization\":\"x\"" + ","
            + "\"organizations\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"personalAccessTokens\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"preferencesGitpodPath\":\"x\"" + "," + "\"profileEnableGitpodPath\":\"x\"" + ","
            + "\"projectCount\":1" + ","
            + "\"projectMemberships\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pronouns\":\"x\"" + "," + "\"publicEmail\":\"x\"" + ","
            + "\"recentlyViewedIssues\":[{\"blocked\": true}]" + ","
            + "\"recentlyViewedItems\":[{\"viewedAt\": \"2024-05-01T10:15:30Z\"}]" + ","
            + "\"recentlyViewedMergeRequests\":[{\"allowCollaboration\": true}]" + ","
            + "\"reviewRequestedMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"runners\":{\"nodes\": [{\"accessLevel\": \"NOT_PROTECTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"savedReplies\":{\"nodes\": [{\"content\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"savedReply\":{\"content\": \"x\"}" + ","
            + "\"snippets\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"starredProjects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"state\":\"active\"" + "," + "\"status\":{\"availability\": \"NOT_SET\"}" + ","
            + "\"timelogs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"todos\":{\"nodes\": [{\"action\": \"assigned\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"twitter\":\"x\"" + "," + "\"type\":\"HUMAN\"" + ","
            + "\"userAchievements\":{\"nodes\": [{\"awardMessage\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"userPermissions\":{\"createSnippet\": true}" + ","
            + "\"userPreferences\":{\"emojiSkinTone\": \"DEFAULT\"}" + "," + "\"username\":\"x\"" + ","
            + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + ","
            + "\"workItemPreferences\":{\"displaySettings\": \"text\"}" + ","
            + "\"workItems\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"workspaces\":{\"nodes\": [{\"actualState\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabCurrentUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.achievementCounts(Paging.first(1), GitLabUserAchievementCountSelector::count));
        values.add(selector.active());
        values.add(selector.admin());
        values.add(selector.aiUserMemory(
                GitLabCurrentUserAiUserMemoryFilterBuilder.builder()
                        .namespaceId("x")
                        .organizationId("x")
                        .build(),
                GitLabAiUserMemorySelector::content));
        values.add(selector.assignedMergeRequests(
                Paging.first(1),
                GitLabCurrentUserAssignedMergeRequestsFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .approver(List.of("x"))
                        .approvedBy(List.of("x"))
                        .releaseTag("x")
                        .iids(List.of("x"))
                        .mergedBy("x")
                        .myReactionEmoji("x")
                        .or(GitLabUnionedMergeRequestFilterInputBuilder.builder()
                                .build())
                        .sourceBranches(List.of("x"))
                        .targetBranches(List.of("x"))
                        .state(GitLabMergeRequestState.MERGED)
                        .draft(true)
                        .blobPath("x")
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deploymentId("x")
                        .environmentName("x")
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .ignoredReviewerUsername("x")
                        .labelName(List.of("x"))
                        .labels(List.of("x"))
                        .mergedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .mergedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .milestoneTitle("x")
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .reviewState(GitLabMergeRequestReviewState.UNREVIEWED)
                        .reviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .not(GitLabMergeRequestsResolverNegatedParamsBuilder.builder()
                                .build())
                        .sort(GitLabMergeRequestSort.MERGED_AT_ASC)
                        .groupId("x")
                        .projectPath("x")
                        .projectId("x")
                        .includeArchived(true)
                        .authorUsername("x")
                        .reviewerUsername("x")
                        .reviewerWildcardId(GitLabReviewerWildcardId.NONE)
                        .build(),
                GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.assigneeOrReviewerMergeRequests(
                Paging.first(1),
                GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .approver(List.of("x"))
                        .approvedBy(List.of("x"))
                        .releaseTag("x")
                        .iids(List.of("x"))
                        .mergedBy("x")
                        .myReactionEmoji("x")
                        .or(GitLabUnionedMergeRequestFilterInputBuilder.builder()
                                .build())
                        .sourceBranches(List.of("x"))
                        .targetBranches(List.of("x"))
                        .state(GitLabMergeRequestState.MERGED)
                        .draft(true)
                        .blobPath("x")
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deploymentId("x")
                        .environmentName("x")
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .ignoredReviewerUsername("x")
                        .labelName(List.of("x"))
                        .labels(List.of("x"))
                        .mergedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .mergedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .milestoneTitle("x")
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .reviewState(GitLabMergeRequestReviewState.UNREVIEWED)
                        .reviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .not(GitLabMergeRequestsResolverNegatedParamsBuilder.builder()
                                .build())
                        .sort(GitLabMergeRequestSort.MERGED_AT_ASC)
                        .groupId("x")
                        .projectPath("x")
                        .projectId("x")
                        .includeArchived(true)
                        .assignedReviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                        .reviewerReviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                        .build(),
                GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.authoredMergeRequests(
                Paging.first(1),
                GitLabCurrentUserAuthoredMergeRequestsFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .approver(List.of("x"))
                        .approvedBy(List.of("x"))
                        .releaseTag("x")
                        .iids(List.of("x"))
                        .mergedBy("x")
                        .myReactionEmoji("x")
                        .or(GitLabUnionedMergeRequestFilterInputBuilder.builder()
                                .build())
                        .sourceBranches(List.of("x"))
                        .targetBranches(List.of("x"))
                        .state(GitLabMergeRequestState.MERGED)
                        .draft(true)
                        .blobPath("x")
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deploymentId("x")
                        .environmentName("x")
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .ignoredReviewerUsername("x")
                        .labelName(List.of("x"))
                        .labels(List.of("x"))
                        .mergedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .mergedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .milestoneTitle("x")
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .reviewState(GitLabMergeRequestReviewState.UNREVIEWED)
                        .reviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .not(GitLabMergeRequestsResolverNegatedParamsBuilder.builder()
                                .build())
                        .sort(GitLabMergeRequestSort.MERGED_AT_ASC)
                        .groupId("x")
                        .projectPath("x")
                        .projectId("x")
                        .includeArchived(true)
                        .assigneeUsername("x")
                        .assigneeUsernames(List.of("x"))
                        .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                        .reviewerUsername("x")
                        .reviewerWildcardId(GitLabReviewerWildcardId.NONE)
                        .includeAssigned(true)
                        .build(),
                GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.avatarUrl());
        values.add(selector.bio());
        values.add(selector.bot());
        values.add(selector.callouts(Paging.first(1), GitLabUserCalloutSelector::dismissedAt));
        values.add(selector.codeSuggestionsContexts());
        values.add(selector.commitEmail());
        values.add(selector.compositeIdentityEnforced());
        values.add(selector.contributedProjects(
                Paging.first(1),
                GitLabCurrentUserContributedProjectsFilterBuilder.builder()
                        .search("x")
                        .sort(GitLabProjectSort.ID_ASC)
                        .minAccessLevel(GitLabAccessLevelEnum.NO_ACCESS)
                        .includePersonal(true)
                        .programmingLanguageName("x")
                        .active(true)
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.contributionCalendar(GitLabUserContributionCalendarSelector::timezone));
        values.add(selector.createdAt());
        values.add(selector.creditsUsage(
                "x",
                GitLabCurrentUserCreditsUsageFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .flowTypes(List.of("x"))
                        .build(),
                GitLabSubscriptionUserCreditsUsageSelector::creditsUsed));
        values.add(selector.customAttributes(GitLabCustomAttributeSelector::key));
        values.add(selector.discord());
        values.add(selector.duoChatAvailable());
        values.add(selector.duoChatAvailableFeatures());
        values.add(selector.duoClassicChatAvailable());
        values.add(selector.duoCodeSuggestionsAvailable());
        values.add(selector.duoStatus(GitLabUserDuoStatusSelector::disabled));
        values.add(selector.email());
        values.add(selector.emails(Paging.first(1), GitLabEmailSelector::confirmedAt));
        values.add(selector.events(
                Paging.first(1),
                GitLabCurrentUserEventsFilterBuilder.builder()
                        .filter(GitLabUserEventFilter.ALL)
                        .build(),
                GitLabEventSelector::action));
        values.add(selector.github());
        values.add(selector.gitpodEnabled());
        values.add(selector.groupCallouts(Paging.first(1), GitLabUserGroupCalloutSelector::dismissedAt));
        values.add(selector.groupCount(GitLabCurrentUserGroupCountFilterBuilder.builder()
                .organizationId("x")
                .build()));
        values.add(selector.groupMemberships(Paging.first(1), GitLabGroupMemberSelector::createdAt));
        values.add(selector.groups(
                Paging.first(1),
                GitLabCurrentUserGroupsFilterBuilder.builder()
                        .permissionScope(GitLabGroupPermission.CREATE_PROJECTS)
                        .search("x")
                        .soloOwned(true)
                        .sort(GitLabGroupSort.SIMILARITY)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.human());
        values.add(selector.id());
        values.add(selector.ide(GitLabIdeSelector::codeSuggestionsEnabled));
        values.add(selector.importSourceUsers(Paging.first(1), GitLabImportSourceUserSelector::createdAt));
        values.add(selector.jobTitle());
        values.add(selector.lastActivityOn());
        values.add(selector.linkedin());
        values.add(selector.location());
        values.add(selector.mergeRequestSavedViews(Paging.first(1), GitLabMergeRequestSavedViewSelector::filters));
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.namespaceCommitEmails(Paging.first(1), GitLabNamespaceCommitEmailSelector::createdAt));
        values.add(selector.organization());
        values.add(selector.organizations(
                Paging.first(1),
                GitLabCurrentUserOrganizationsFilterBuilder.builder()
                        .search("x")
                        .excludeDefault(true)
                        .state(GitLabOrganizationState.UNCONFIRMED)
                        .soloOwned(true)
                        .build(),
                GitLabOrganizationSelector::avatarUrl));
        values.add(selector.personalAccessTokens(
                Paging.first(1),
                GitLabCurrentUserPersonalAccessTokensFilterBuilder.builder()
                        .id("x")
                        .search("x")
                        .sort(GitLabAccessTokenSort.CREATED_DESC)
                        .state(GitLabAccessTokenState.ACTIVE)
                        .revoked(true)
                        .expiresBefore(LocalDate.of(2024, 5, 1))
                        .expiresAfter(LocalDate.of(2024, 5, 1))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .lastUsedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .lastUsedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitLabPersonalAccessTokenSelector::active));
        values.add(selector.preferencesGitpodPath());
        values.add(selector.profileEnableGitpodPath());
        values.add(selector.projectCount(GitLabCurrentUserProjectCountFilterBuilder.builder()
                .organizationId("x")
                .build()));
        values.add(selector.projectMemberships(Paging.first(1), GitLabProjectMemberSelector::createdAt));
        values.add(selector.pronouns());
        values.add(selector.publicEmail());
        values.add(selector.recentlyViewedIssues(GitLabIssueSelector::blocked));
        values.add(selector.recentlyViewedItems(GitLabRecentlyViewedItemSelector::viewedAt));
        values.add(selector.recentlyViewedMergeRequests(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.reviewRequestedMergeRequests(
                Paging.first(1),
                GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .approver(List.of("x"))
                        .approvedBy(List.of("x"))
                        .releaseTag("x")
                        .iids(List.of("x"))
                        .mergedBy("x")
                        .myReactionEmoji("x")
                        .or(GitLabUnionedMergeRequestFilterInputBuilder.builder()
                                .build())
                        .sourceBranches(List.of("x"))
                        .targetBranches(List.of("x"))
                        .state(GitLabMergeRequestState.MERGED)
                        .draft(true)
                        .blobPath("x")
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deploymentId("x")
                        .environmentName("x")
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .ignoredReviewerUsername("x")
                        .labelName(List.of("x"))
                        .labels(List.of("x"))
                        .mergedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .mergedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .milestoneTitle("x")
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .reviewState(GitLabMergeRequestReviewState.UNREVIEWED)
                        .reviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .not(GitLabMergeRequestsResolverNegatedParamsBuilder.builder()
                                .build())
                        .sort(GitLabMergeRequestSort.MERGED_AT_ASC)
                        .groupId("x")
                        .projectPath("x")
                        .projectId("x")
                        .includeArchived(true)
                        .authorUsername("x")
                        .assigneeUsername("x")
                        .assigneeUsernames(List.of("x"))
                        .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                        .build(),
                GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.runners(
                Paging.first(1),
                GitLabCurrentUserRunnersFilterBuilder.builder()
                        .active(true)
                        .paused(true)
                        .status(GitLabCiRunnerStatus.ONLINE)
                        .type(GitLabCiRunnerType.INSTANCE_TYPE)
                        .tagList(List.of("x"))
                        .search("x")
                        .sort(GitLabCiRunnerSort.CONTACTED_ASC)
                        .upgradeStatus(GitLabCiRunnerUpgradeStatus.INVALID)
                        .creatorId("x")
                        .creatorUsername("x")
                        .versionPrefix("x")
                        .ownerFullPath("x")
                        .assignableToProjectPath("x")
                        .build(),
                GitLabCiRunnerSelector::accessLevel));
        values.add(selector.savedReplies(Paging.first(1), GitLabSavedReplySelector::content));
        values.add(selector.savedReply("x", GitLabSavedReplySelector::content));
        values.add(selector.snippets(
                Paging.first(1),
                GitLabCurrentUserSnippetsFilterBuilder.builder()
                        .ids(List.of("x"))
                        .visibility(GitLabVisibilityScopesEnum.PRIVATE)
                        .type(GitLabTypeEnum.PERSONAL)
                        .build(),
                GitLabSnippetSelector::createdAt));
        values.add(selector.starredProjects(
                Paging.first(1),
                GitLabCurrentUserStarredProjectsFilterBuilder.builder()
                        .search("x")
                        .active(true)
                        .sort(GitLabProjectSort.ID_ASC)
                        .minAccessLevel(GitLabAccessLevelEnum.NO_ACCESS)
                        .programmingLanguageName("x")
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.state());
        values.add(selector.status(GitLabUserStatusSelector::availability));
        values.add(selector.timelogs(
                Paging.first(1),
                GitLabCurrentUserTimelogsFilterBuilder.builder()
                        .startDate(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .endDate(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .startTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .endTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .projectId("x")
                        .groupId("x")
                        .username("x")
                        .sort(GitLabTimelogSort.SPENT_AT_ASC)
                        .build(),
                GitLabTimelogSelector::id));
        values.add(selector.todos(
                Paging.first(1),
                GitLabCurrentUserTodosFilterBuilder.builder()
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
        values.add(selector.twitter());
        values.add(selector.type());
        values.add(selector.userAchievements(
                Paging.first(1),
                GitLabCurrentUserUserAchievementsFilterBuilder.builder()
                        .includeHidden(true)
                        .build(),
                GitLabUserAchievementSelector::awardMessage));
        values.add(selector.userPermissions(GitLabUserPermissionsSelector::createSnippet));
        values.add(selector.userPreferences(GitLabUserPreferencesSelector::emojiSkinTone));
        values.add(selector.username());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.workItemPreferences(
                "x",
                GitLabCurrentUserWorkItemPreferencesFilterBuilder.builder()
                        .workItemTypeId("x")
                        .build(),
                GitLabWorkItemTypesUserPreferenceSelector::displaySettings));
        values.add(selector.workItems(
                Paging.first(1),
                GitLabCurrentUserWorkItemsFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .ids(List.of("x"))
                        .authorUsername("x")
                        .confidential(true)
                        .assigneeUsernames(List.of("x"))
                        .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                        .labelName(List.of("x"))
                        .milestoneTitle(List.of("x"))
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .myReactionEmoji("x")
                        .iids(List.of("x"))
                        .state(GitLabIssuableState.OPENED)
                        .types(List.of(GitLabIssueType.ISSUE))
                        .workItemTypeIds(List.of("x"))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .dueBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .dueAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .relativeDateFilters(GitLabWorkItemRelativeDateFiltersInputBuilder.builder()
                                .build())
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .not(GitLabNegatedWorkItemFilterInputBuilder.builder().build())
                        .or(GitLabUnionedWorkItemFilterInputBuilder.builder().build())
                        .hierarchyFilters(
                                GitLabHierarchyFilterInputBuilder.builder().build())
                        .parentIds(List.of("x"))
                        .parentWildcardId(GitLabWorkItemParentWildcardId.NONE)
                        .includeDescendantWorkItems(true)
                        .releaseTag(List.of("x"))
                        .releaseTagWildcardId(GitLabReleaseTagWildcardId.NONE)
                        .crmContactId("x")
                        .crmOrganizationId("x")
                        .sort(GitLabWorkItemSort.CLOSED_AT_ASC)
                        .build(),
                GitLabWorkItemSelector::archived));
        values.add(selector.workspaces(
                Paging.first(1),
                GitLabCurrentUserWorkspacesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .projectIds(List.of("x"))
                        .actualStates(List.of("x"))
                        .agentIds(List.of("x"))
                        .includeActualStates(List.of("x"))
                        .build(),
                GitLabWorkspaceSelector::actualState));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCurrentUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiUserMemory(GitLabAiUserMemorySelector::content));
        values.add(selector.assignedMergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.assigneeOrReviewerMergeRequests(
                Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.authoredMergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.contributedProjects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.creditsUsage("x", GitLabSubscriptionUserCreditsUsageSelector::creditsUsed));
        values.add(selector.events(Paging.first(1), GitLabEventSelector::action));
        values.add(selector.groupCount());
        values.add(selector.groups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.organizations(Paging.first(1), GitLabOrganizationSelector::avatarUrl));
        values.add(selector.personalAccessTokens(Paging.first(1), GitLabPersonalAccessTokenSelector::active));
        values.add(selector.projectCount());
        values.add(
                selector.reviewRequestedMergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.runners(Paging.first(1), GitLabCiRunnerSelector::accessLevel));
        values.add(selector.snippets(Paging.first(1), GitLabSnippetSelector::createdAt));
        values.add(selector.starredProjects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.timelogs(Paging.first(1), GitLabTimelogSelector::id));
        values.add(selector.todos(Paging.first(1), GitLabTodoSelector::action));
        values.add(selector.userAchievements(Paging.first(1), GitLabUserAchievementSelector::awardMessage));
        values.add(selector.workItemPreferences("x", GitLabWorkItemTypesUserPreferenceSelector::displaySettings));
        values.add(selector.workItems(Paging.first(1), GitLabWorkItemSelector::archived));
        values.add(selector.workspaces(Paging.first(1), GitLabWorkspaceSelector::actualState));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCurrentUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCurrentUserSelectorImpl::new, GitLabCurrentUserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(1), false, null),
                        true,
                        true,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of("x"),
                        "x",
                        true,
                        new Connection<>(List.of(1.5), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1.5,
                        List.of("x"),
                        "x",
                        true,
                        List.of("x"),
                        true,
                        true,
                        true,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitLabEventAction.CREATED), false, null),
                        "x",
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        "x",
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        "x",
                        new Connection<>(List.of(GitLabJson.of(TEXT)), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        List.of(true),
                        List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)),
                        List.of(true),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabCiRunnerAccessLevel.NOT_PROTECTED), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        GitLabUserState.ACTIVE,
                        GitLabAvailabilityEnum.NOT_SET,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        "x",
                        GitLabUserType.HUMAN,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        GitLabEmojiSkinTone.DEFAULT,
                        "x",
                        "x",
                        "x",
                        GitLabJson.of(TEXT),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCurrentUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCurrentUserSelectorImpl::new, GitLabCurrentUserSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        1.5,
                        new Connection<>(List.of(GitLabEventAction.CREATED), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabCiRunnerAccessLevel.NOT_PROTECTED), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        new Connection<>(List.of("x"), false, null),
                        GitLabJson.of(TEXT),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null));
    }
}
