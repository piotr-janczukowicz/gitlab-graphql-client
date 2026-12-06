package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAvailabilityEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmojiSkinTone;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIdeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantAssignedMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantAuthoredMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantContributedProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantGroupCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantProjectCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantSnippetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantStarredProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantTimelogsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantUserAchievementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantWorkspacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsResolverNegatedParamsBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCommitEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPersonalAccessTokenSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReviewerWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSavedReplySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoTargetEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedMergeRequestFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserContributionCalendarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserDuoStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserEventFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserMergeRequestInteractionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPreferencesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityScopesEnum;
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
class GitLabMergeRequestParticipantSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"achievementCounts\":{\"nodes\": [{\"count\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"active\":true" + ","
            + "\"assignedMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"authoredMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"avatarUrl\":\"x\"" + "," + "\"bio\":\"x\"" + "," + "\"bot\":true" + ","
            + "\"callouts\":{\"nodes\": [{\"dismissedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"commitEmail\":\"x\"" + "," + "\"compositeIdentityEnforced\":true" + ","
            + "\"contributedProjects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"contributionCalendar\":{\"timezone\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"customAttributes\":[{\"key\": \"x\"}]" + "," + "\"discord\":\"x\"" + ","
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
            + "\"jobTitle\":\"x\"" + "," + "\"lastActivityOn\":\"2024-05-01\"" + "," + "\"linkedin\":\"x\"" + ","
            + "\"location\":\"x\"" + "," + "\"mergeRequestInteraction\":{\"approved\": true}" + "," + "\"name\":\"x\""
            + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"namespaceCommitEmails\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"organization\":\"x\"" + ","
            + "\"organizations\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"personalAccessTokens\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"preferencesGitpodPath\":\"x\"" + "," + "\"profileEnableGitpodPath\":\"x\"" + ","
            + "\"projectCount\":1" + ","
            + "\"projectMemberships\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pronouns\":\"x\"" + "," + "\"publicEmail\":\"x\"" + ","
            + "\"reviewRequestedMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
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
            + "\"workspaces\":{\"nodes\": [{\"actualState\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabMergeRequestParticipantSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.achievementCounts(Paging.first(1), GitLabUserAchievementCountSelector::count));
        values.add(selector.active());
        values.add(selector.assignedMergeRequests(
                Paging.first(1),
                GitLabMergeRequestParticipantAssignedMergeRequestsFilterBuilder.builder()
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
        values.add(selector.authoredMergeRequests(
                Paging.first(1),
                GitLabMergeRequestParticipantAuthoredMergeRequestsFilterBuilder.builder()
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
        values.add(selector.commitEmail());
        values.add(selector.compositeIdentityEnforced());
        values.add(selector.contributedProjects(
                Paging.first(1),
                GitLabMergeRequestParticipantContributedProjectsFilterBuilder.builder()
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
        values.add(selector.customAttributes(GitLabCustomAttributeSelector::key));
        values.add(selector.discord());
        values.add(selector.duoStatus(GitLabUserDuoStatusSelector::disabled));
        values.add(selector.email());
        values.add(selector.emails(Paging.first(1), GitLabEmailSelector::confirmedAt));
        values.add(selector.events(
                Paging.first(1),
                GitLabMergeRequestParticipantEventsFilterBuilder.builder()
                        .filter(GitLabUserEventFilter.ALL)
                        .build(),
                GitLabEventSelector::action));
        values.add(selector.github());
        values.add(selector.gitpodEnabled());
        values.add(selector.groupCallouts(Paging.first(1), GitLabUserGroupCalloutSelector::dismissedAt));
        values.add(selector.groupCount(GitLabMergeRequestParticipantGroupCountFilterBuilder.builder()
                .organizationId("x")
                .build()));
        values.add(selector.groupMemberships(Paging.first(1), GitLabGroupMemberSelector::createdAt));
        values.add(selector.groups(
                Paging.first(1),
                GitLabMergeRequestParticipantGroupsFilterBuilder.builder()
                        .permissionScope(GitLabGroupPermission.CREATE_PROJECTS)
                        .search("x")
                        .soloOwned(true)
                        .sort(GitLabGroupSort.SIMILARITY)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.human());
        values.add(selector.id());
        values.add(selector.ide(GitLabIdeSelector::codeSuggestionsEnabled));
        values.add(selector.jobTitle());
        values.add(selector.lastActivityOn());
        values.add(selector.linkedin());
        values.add(selector.location());
        values.add(selector.mergeRequestInteraction(GitLabUserMergeRequestInteractionSelector::approved));
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.namespaceCommitEmails(Paging.first(1), GitLabNamespaceCommitEmailSelector::createdAt));
        values.add(selector.organization());
        values.add(selector.organizations(
                Paging.first(1),
                GitLabMergeRequestParticipantOrganizationsFilterBuilder.builder()
                        .search("x")
                        .excludeDefault(true)
                        .state(GitLabOrganizationState.UNCONFIRMED)
                        .soloOwned(true)
                        .build(),
                GitLabOrganizationSelector::avatarUrl));
        values.add(selector.personalAccessTokens(
                Paging.first(1),
                GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder.builder()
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
        values.add(selector.projectCount(GitLabMergeRequestParticipantProjectCountFilterBuilder.builder()
                .organizationId("x")
                .build()));
        values.add(selector.projectMemberships(Paging.first(1), GitLabProjectMemberSelector::createdAt));
        values.add(selector.pronouns());
        values.add(selector.publicEmail());
        values.add(selector.reviewRequestedMergeRequests(
                Paging.first(1),
                GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilterBuilder.builder()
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
        values.add(selector.savedReplies(Paging.first(1), GitLabSavedReplySelector::content));
        values.add(selector.savedReply("x", GitLabSavedReplySelector::content));
        values.add(selector.snippets(
                Paging.first(1),
                GitLabMergeRequestParticipantSnippetsFilterBuilder.builder()
                        .ids(List.of("x"))
                        .visibility(GitLabVisibilityScopesEnum.PRIVATE)
                        .type(GitLabTypeEnum.PERSONAL)
                        .build(),
                GitLabSnippetSelector::createdAt));
        values.add(selector.starredProjects(
                Paging.first(1),
                GitLabMergeRequestParticipantStarredProjectsFilterBuilder.builder()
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
                GitLabMergeRequestParticipantTimelogsFilterBuilder.builder()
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
                GitLabMergeRequestParticipantTodosFilterBuilder.builder()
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
                GitLabMergeRequestParticipantUserAchievementsFilterBuilder.builder()
                        .includeHidden(true)
                        .build(),
                GitLabUserAchievementSelector::awardMessage));
        values.add(selector.userPermissions(GitLabUserPermissionsSelector::createSnippet));
        values.add(selector.userPreferences(GitLabUserPreferencesSelector::emojiSkinTone));
        values.add(selector.username());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.workspaces(
                Paging.first(1),
                GitLabMergeRequestParticipantWorkspacesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .projectIds(List.of("x"))
                        .actualStates(List.of("x"))
                        .agentIds(List.of("x"))
                        .includeActualStates(List.of("x"))
                        .build(),
                GitLabWorkspaceSelector::actualState));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMergeRequestParticipantSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignedMergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.authoredMergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.contributedProjects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.events(Paging.first(1), GitLabEventSelector::action));
        values.add(selector.groupCount());
        values.add(selector.groups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.organizations(Paging.first(1), GitLabOrganizationSelector::avatarUrl));
        values.add(selector.personalAccessTokens(Paging.first(1), GitLabPersonalAccessTokenSelector::active));
        values.add(selector.projectCount());
        values.add(
                selector.reviewRequestedMergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.snippets(Paging.first(1), GitLabSnippetSelector::createdAt));
        values.add(selector.starredProjects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.timelogs(Paging.first(1), GitLabTimelogSelector::id));
        values.add(selector.todos(Paging.first(1), GitLabTodoSelector::action));
        values.add(selector.userAchievements(Paging.first(1), GitLabUserAchievementSelector::awardMessage));
        values.add(selector.workspaces(Paging.first(1), GitLabWorkspaceSelector::actualState));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestParticipantSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestParticipantSelectorImpl::new,
                GitLabMergeRequestParticipantSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(1), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        true,
                        new Connection<>(List.of(1.5), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of("x"),
                        "x",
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
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        "x",
                        true,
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
                        new Connection<>(List.of(true), false, null),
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
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMergeRequestParticipantSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestParticipantSelectorImpl::new,
                GitLabMergeRequestParticipantSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(GitLabEventAction.CREATED), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null));
    }
}
