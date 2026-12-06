package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUserMemorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAiUserMemoryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAiUserMemoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAssignedMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAssignedMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAuthoredMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserAuthoredMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserContributedProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserContributedProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserCreditsUsageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserCreditsUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserEventsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserGroupCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserGroupCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserGroupsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserOrganizationsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserPersonalAccessTokensFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserPersonalAccessTokensFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserProjectCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserProjectCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserReviewRequestedMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserRunnersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserRunnersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserSnippetsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserSnippetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserStarredProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserStarredProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserTimelogsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserTimelogsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserTodosFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserUserAchievementsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserUserAchievementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkItemPreferencesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkItemPreferencesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkspacesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserWorkspacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHierarchyFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIdeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSavedViewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsResolverNegatedParams;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCommitEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedWorkItemFilterInput;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedMergeRequestFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedWorkItemFilterInput;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelativeDateFiltersInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypesUserPreferenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCurrentUserSelectorImpl implements GitLabCurrentUserSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_ORGANIZATIONS_ORGANIZATION_ID = "OrganizationsOrganizationID";
    private static final String TYPE_ISSUABLE_SEARCHABLE_FIELD_NON_NULL_LIST = "[IssuableSearchableField!]";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String TYPE_UNIONED_MERGE_REQUEST_FILTER_INPUT = "UnionedMergeRequestFilterInput";
    private static final String TYPE_MERGE_REQUEST_STATE = "MergeRequestState";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_TIME = "Time";
    private static final String TYPE_STRING_LIST = "[String]";
    private static final String TYPE_MILESTONE_WILDCARD_ID = "MilestoneWildcardId";
    private static final String TYPE_MERGE_REQUEST_REVIEW_STATE = "MergeRequestReviewState";
    private static final String TYPE_MERGE_REQUEST_REVIEW_STATE_NON_NULL_LIST = "[MergeRequestReviewState!]";
    private static final String TYPE_SUBSCRIPTION_STATUS = "SubscriptionStatus";
    private static final String TYPE_MERGE_REQUESTS_RESOLVER_NEGATED_PARAMS = "MergeRequestsResolverNegatedParams";
    private static final String TYPE_MERGE_REQUEST_SORT = "MergeRequestSort";
    private static final String TYPE_GROUP_ID = "GroupID";
    private static final String TYPE_PROJECT_ID = "ProjectID";
    private static final String TYPE_ASSIGNEE_WILDCARD_ID = "AssigneeWildcardId";
    private static final String TYPE_ID_NON_NULL_LIST = "[ID!]";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_ACTIVE = "active";
    private static final String PARAM_FILTER = "filter";
    private static final String ORGANIZATION_ID = "organizationId";
    private static final String SEARCH = "search";
    private static final String IN = "in";
    private static final String APPROVER = "approver";
    private static final String APPROVED_BY = "approvedBy";
    private static final String RELEASE_TAG = "releaseTag";
    private static final String IIDS = "iids";
    private static final String MERGED_BY = "mergedBy";
    private static final String MY_REACTION_EMOJI = "myReactionEmoji";
    private static final String OR = "or";
    private static final String SOURCE_BRANCHES = "sourceBranches";
    private static final String TARGET_BRANCHES = "targetBranches";
    private static final String PARAM_STATE = "state";
    private static final String DRAFT = "draft";
    private static final String BLOB_PATH = "blobPath";
    private static final String CLOSED_AFTER = "closedAfter";
    private static final String CLOSED_BEFORE = "closedBefore";
    private static final String CREATED_AFTER = "createdAfter";
    private static final String CREATED_BEFORE = "createdBefore";
    private static final String DEPLOYED_AFTER = "deployedAfter";
    private static final String DEPLOYED_BEFORE = "deployedBefore";
    private static final String DEPLOYMENT_ID = "deploymentId";
    private static final String ENVIRONMENT_NAME = "environmentName";
    private static final String UPDATED_AFTER = "updatedAfter";
    private static final String UPDATED_BEFORE = "updatedBefore";
    private static final String IGNORED_REVIEWER_USERNAME = "ignoredReviewerUsername";
    private static final String LABEL_NAME = "labelName";
    private static final String LABELS = "labels";
    private static final String MERGED_AFTER = "mergedAfter";
    private static final String MERGED_BEFORE = "mergedBefore";
    private static final String MILESTONE_TITLE = "milestoneTitle";
    private static final String MILESTONE_WILDCARD_ID = "milestoneWildcardId";
    private static final String REVIEW_STATE = "reviewState";
    private static final String REVIEW_STATES = "reviewStates";
    private static final String SUBSCRIBED = "subscribed";
    private static final String NOT = "not";
    private static final String SORT = "sort";
    private static final String GROUP_ID = "groupId";
    private static final String PROJECT_PATH = "projectPath";
    private static final String PROJECT_ID = "projectId";
    private static final String INCLUDE_ARCHIVED = "includeArchived";
    private static final String AUTHOR_USERNAME = "authorUsername";
    private static final String ASSIGNEE_USERNAMES = "assigneeUsernames";
    private static final String ASSIGNEE_WILDCARD_ID = "assigneeWildcardId";
    private static final String PARAM_NAMESPACE_PATH = "namespacePath";
    private static final String PARAM_ID = "id";
    private static final String PARAM_TYPE = "type";
    private static final String IDS = "ids";

    private final Cursor cursor;

    GitLabCurrentUserSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> achievementCounts(
            final Paging paging, final Function<GitLabUserAchievementCountSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "achievementCounts",
                child -> selection.apply(new GitLabUserAchievementCountSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Boolean active() {
        return cursor.scalar(PARAM_ACTIVE, LeafType.BOOLEAN);
    }

    @Override
    public boolean admin() {
        return cursor.requiredScalar("admin", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiUserMemory(
            final GitLabCurrentUserAiUserMemoryFilter filter, final Function<GitLabAiUserMemorySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "aiUserMemory",
                child -> selection.apply(new GitLabAiUserMemorySelectorImpl(child)),
                Argument.of("namespaceId", "NamespaceID", filter.namespaceId()),
                Argument.of(ORGANIZATION_ID, TYPE_ORGANIZATIONS_ORGANIZATION_ID, filter.organizationId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiUserMemory(
            final Function<GitLabAiUserMemorySelector, R> selection) {
        return aiUserMemory(GitLabCurrentUserAiUserMemoryFilterBuilder.builder().build(), selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> assignedMergeRequests(
            final Paging paging,
            final GitLabCurrentUserAssignedMergeRequestsFilter filter,
            final Function<GitLabMergeRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "assignedMergeRequests",
                child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        IN,
                        TYPE_ISSUABLE_SEARCHABLE_FIELD_NON_NULL_LIST,
                        filter.in(),
                        GitLabIssuableSearchableField::value),
                Argument.of(APPROVER, TYPE_STRING_NON_NULL_LIST, filter.approver()),
                Argument.of(APPROVED_BY, TYPE_STRING_NON_NULL_LIST, filter.approvedBy()),
                Argument.of(RELEASE_TAG, TYPE_STRING, filter.releaseTag()),
                Argument.of(IIDS, TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of(MERGED_BY, TYPE_STRING, filter.mergedBy()),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        OR,
                        TYPE_UNIONED_MERGE_REQUEST_FILTER_INPUT,
                        filter.or(),
                        GitLabUnionedMergeRequestFilterInput::toVariable),
                Argument.of(SOURCE_BRANCHES, TYPE_STRING_NON_NULL_LIST, filter.sourceBranches()),
                Argument.of(TARGET_BRANCHES, TYPE_STRING_NON_NULL_LIST, filter.targetBranches()),
                Argument.of(PARAM_STATE, TYPE_MERGE_REQUEST_STATE, filter.state(), GitLabMergeRequestState::value),
                Argument.of(DRAFT, TYPE_BOOLEAN, filter.draft()),
                Argument.of(BLOB_PATH, TYPE_STRING, filter.blobPath()),
                Argument.of(CLOSED_AFTER, TYPE_TIME, filter.closedAfter()),
                Argument.of(CLOSED_BEFORE, TYPE_TIME, filter.closedBefore()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(DEPLOYED_AFTER, TYPE_TIME, filter.deployedAfter()),
                Argument.of(DEPLOYED_BEFORE, TYPE_TIME, filter.deployedBefore()),
                Argument.of(DEPLOYMENT_ID, TYPE_STRING, filter.deploymentId()),
                Argument.of(ENVIRONMENT_NAME, TYPE_STRING, filter.environmentName()),
                Argument.of(UPDATED_AFTER, TYPE_TIME, filter.updatedAfter()),
                Argument.of(UPDATED_BEFORE, TYPE_TIME, filter.updatedBefore()),
                Argument.of(IGNORED_REVIEWER_USERNAME, TYPE_STRING, filter.ignoredReviewerUsername()),
                Argument.of(LABEL_NAME, TYPE_STRING_LIST, filter.labelName()),
                Argument.of(LABELS, TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of(MERGED_AFTER, TYPE_TIME, filter.mergedAfter()),
                Argument.of(MERGED_BEFORE, TYPE_TIME, filter.mergedBefore()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(
                        MILESTONE_WILDCARD_ID,
                        TYPE_MILESTONE_WILDCARD_ID,
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of(
                        REVIEW_STATE,
                        TYPE_MERGE_REQUEST_REVIEW_STATE,
                        filter.reviewState(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(
                        REVIEW_STATES,
                        TYPE_MERGE_REQUEST_REVIEW_STATE_NON_NULL_LIST,
                        filter.reviewStates(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(SUBSCRIBED, TYPE_SUBSCRIPTION_STATUS, filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        NOT,
                        TYPE_MERGE_REQUESTS_RESOLVER_NEGATED_PARAMS,
                        filter.not(),
                        GitLabMergeRequestsResolverNegatedParams::toVariable),
                Argument.of(SORT, TYPE_MERGE_REQUEST_SORT, filter.sort(), GitLabMergeRequestSort::value),
                Argument.of(GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of(PROJECT_PATH, TYPE_STRING, filter.projectPath()),
                Argument.of(PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of(AUTHOR_USERNAME, TYPE_STRING, filter.authorUsername()),
                Argument.of("reviewerUsername", TYPE_STRING, filter.reviewerUsername()),
                Argument.of(
                        "reviewerWildcardId",
                        "ReviewerWildcardId",
                        filter.reviewerWildcardId(),
                        GitLabReviewerWildcardId::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignedMergeRequests(
            final Paging paging, final Function<GitLabMergeRequestSelector, R> selection) {
        return assignedMergeRequests(
                paging,
                GitLabCurrentUserAssignedMergeRequestsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> assigneeOrReviewerMergeRequests(
            final Paging paging,
            final GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilter filter,
            final Function<GitLabMergeRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "assigneeOrReviewerMergeRequests",
                child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        IN,
                        TYPE_ISSUABLE_SEARCHABLE_FIELD_NON_NULL_LIST,
                        filter.in(),
                        GitLabIssuableSearchableField::value),
                Argument.of(APPROVER, TYPE_STRING_NON_NULL_LIST, filter.approver()),
                Argument.of(APPROVED_BY, TYPE_STRING_NON_NULL_LIST, filter.approvedBy()),
                Argument.of(RELEASE_TAG, TYPE_STRING, filter.releaseTag()),
                Argument.of(IIDS, TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of(MERGED_BY, TYPE_STRING, filter.mergedBy()),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        OR,
                        TYPE_UNIONED_MERGE_REQUEST_FILTER_INPUT,
                        filter.or(),
                        GitLabUnionedMergeRequestFilterInput::toVariable),
                Argument.of(SOURCE_BRANCHES, TYPE_STRING_NON_NULL_LIST, filter.sourceBranches()),
                Argument.of(TARGET_BRANCHES, TYPE_STRING_NON_NULL_LIST, filter.targetBranches()),
                Argument.of(PARAM_STATE, TYPE_MERGE_REQUEST_STATE, filter.state(), GitLabMergeRequestState::value),
                Argument.of(DRAFT, TYPE_BOOLEAN, filter.draft()),
                Argument.of(BLOB_PATH, TYPE_STRING, filter.blobPath()),
                Argument.of(CLOSED_AFTER, TYPE_TIME, filter.closedAfter()),
                Argument.of(CLOSED_BEFORE, TYPE_TIME, filter.closedBefore()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(DEPLOYED_AFTER, TYPE_TIME, filter.deployedAfter()),
                Argument.of(DEPLOYED_BEFORE, TYPE_TIME, filter.deployedBefore()),
                Argument.of(DEPLOYMENT_ID, TYPE_STRING, filter.deploymentId()),
                Argument.of(ENVIRONMENT_NAME, TYPE_STRING, filter.environmentName()),
                Argument.of(UPDATED_AFTER, TYPE_TIME, filter.updatedAfter()),
                Argument.of(UPDATED_BEFORE, TYPE_TIME, filter.updatedBefore()),
                Argument.of(IGNORED_REVIEWER_USERNAME, TYPE_STRING, filter.ignoredReviewerUsername()),
                Argument.of(LABEL_NAME, TYPE_STRING_LIST, filter.labelName()),
                Argument.of(LABELS, TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of(MERGED_AFTER, TYPE_TIME, filter.mergedAfter()),
                Argument.of(MERGED_BEFORE, TYPE_TIME, filter.mergedBefore()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(
                        MILESTONE_WILDCARD_ID,
                        TYPE_MILESTONE_WILDCARD_ID,
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of(
                        REVIEW_STATE,
                        TYPE_MERGE_REQUEST_REVIEW_STATE,
                        filter.reviewState(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(
                        REVIEW_STATES,
                        TYPE_MERGE_REQUEST_REVIEW_STATE_NON_NULL_LIST,
                        filter.reviewStates(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(SUBSCRIBED, TYPE_SUBSCRIPTION_STATUS, filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        NOT,
                        TYPE_MERGE_REQUESTS_RESOLVER_NEGATED_PARAMS,
                        filter.not(),
                        GitLabMergeRequestsResolverNegatedParams::toVariable),
                Argument.of(SORT, TYPE_MERGE_REQUEST_SORT, filter.sort(), GitLabMergeRequestSort::value),
                Argument.of(GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of(PROJECT_PATH, TYPE_STRING, filter.projectPath()),
                Argument.of(PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of(
                        "assignedReviewStates",
                        TYPE_MERGE_REQUEST_REVIEW_STATE_NON_NULL_LIST,
                        filter.assignedReviewStates(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(
                        "reviewerReviewStates",
                        TYPE_MERGE_REQUEST_REVIEW_STATE_NON_NULL_LIST,
                        filter.reviewerReviewStates(),
                        GitLabMergeRequestReviewState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assigneeOrReviewerMergeRequests(
            final Paging paging, final Function<GitLabMergeRequestSelector, R> selection) {
        return assigneeOrReviewerMergeRequests(
                paging,
                GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> authoredMergeRequests(
            final Paging paging,
            final GitLabCurrentUserAuthoredMergeRequestsFilter filter,
            final Function<GitLabMergeRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "authoredMergeRequests",
                child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        IN,
                        TYPE_ISSUABLE_SEARCHABLE_FIELD_NON_NULL_LIST,
                        filter.in(),
                        GitLabIssuableSearchableField::value),
                Argument.of(APPROVER, TYPE_STRING_NON_NULL_LIST, filter.approver()),
                Argument.of(APPROVED_BY, TYPE_STRING_NON_NULL_LIST, filter.approvedBy()),
                Argument.of(RELEASE_TAG, TYPE_STRING, filter.releaseTag()),
                Argument.of(IIDS, TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of(MERGED_BY, TYPE_STRING, filter.mergedBy()),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        OR,
                        TYPE_UNIONED_MERGE_REQUEST_FILTER_INPUT,
                        filter.or(),
                        GitLabUnionedMergeRequestFilterInput::toVariable),
                Argument.of(SOURCE_BRANCHES, TYPE_STRING_NON_NULL_LIST, filter.sourceBranches()),
                Argument.of(TARGET_BRANCHES, TYPE_STRING_NON_NULL_LIST, filter.targetBranches()),
                Argument.of(PARAM_STATE, TYPE_MERGE_REQUEST_STATE, filter.state(), GitLabMergeRequestState::value),
                Argument.of(DRAFT, TYPE_BOOLEAN, filter.draft()),
                Argument.of(BLOB_PATH, TYPE_STRING, filter.blobPath()),
                Argument.of(CLOSED_AFTER, TYPE_TIME, filter.closedAfter()),
                Argument.of(CLOSED_BEFORE, TYPE_TIME, filter.closedBefore()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(DEPLOYED_AFTER, TYPE_TIME, filter.deployedAfter()),
                Argument.of(DEPLOYED_BEFORE, TYPE_TIME, filter.deployedBefore()),
                Argument.of(DEPLOYMENT_ID, TYPE_STRING, filter.deploymentId()),
                Argument.of(ENVIRONMENT_NAME, TYPE_STRING, filter.environmentName()),
                Argument.of(UPDATED_AFTER, TYPE_TIME, filter.updatedAfter()),
                Argument.of(UPDATED_BEFORE, TYPE_TIME, filter.updatedBefore()),
                Argument.of(IGNORED_REVIEWER_USERNAME, TYPE_STRING, filter.ignoredReviewerUsername()),
                Argument.of(LABEL_NAME, TYPE_STRING_LIST, filter.labelName()),
                Argument.of(LABELS, TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of(MERGED_AFTER, TYPE_TIME, filter.mergedAfter()),
                Argument.of(MERGED_BEFORE, TYPE_TIME, filter.mergedBefore()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(
                        MILESTONE_WILDCARD_ID,
                        TYPE_MILESTONE_WILDCARD_ID,
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of(
                        REVIEW_STATE,
                        TYPE_MERGE_REQUEST_REVIEW_STATE,
                        filter.reviewState(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(
                        REVIEW_STATES,
                        TYPE_MERGE_REQUEST_REVIEW_STATE_NON_NULL_LIST,
                        filter.reviewStates(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(SUBSCRIBED, TYPE_SUBSCRIPTION_STATUS, filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        NOT,
                        TYPE_MERGE_REQUESTS_RESOLVER_NEGATED_PARAMS,
                        filter.not(),
                        GitLabMergeRequestsResolverNegatedParams::toVariable),
                Argument.of(SORT, TYPE_MERGE_REQUEST_SORT, filter.sort(), GitLabMergeRequestSort::value),
                Argument.of(GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of(PROJECT_PATH, TYPE_STRING, filter.projectPath()),
                Argument.of(PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of("assigneeUsername", TYPE_STRING, filter.assigneeUsername()),
                Argument.of(ASSIGNEE_USERNAMES, TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        ASSIGNEE_WILDCARD_ID,
                        TYPE_ASSIGNEE_WILDCARD_ID,
                        filter.assigneeWildcardId(),
                        GitLabAssigneeWildcardId::value),
                Argument.of("reviewerUsername", TYPE_STRING, filter.reviewerUsername()),
                Argument.of(
                        "reviewerWildcardId",
                        "ReviewerWildcardId",
                        filter.reviewerWildcardId(),
                        GitLabReviewerWildcardId::value),
                Argument.of("includeAssigned", TYPE_BOOLEAN, filter.includeAssigned()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> authoredMergeRequests(
            final Paging paging, final Function<GitLabMergeRequestSelector, R> selection) {
        return authoredMergeRequests(
                paging,
                GitLabCurrentUserAuthoredMergeRequestsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String bio() {
        return cursor.scalar("bio", LeafType.STRING);
    }

    @Override
    public boolean bot() {
        return cursor.requiredScalar("bot", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> callouts(
            final Paging paging, final Function<GitLabUserCalloutSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "callouts",
                child -> selection.apply(new GitLabUserCalloutSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public List<String> codeSuggestionsContexts() {
        return cursor.requiredScalarList("codeSuggestionsContexts", LeafType.STRING);
    }

    @Override
    public @Nullable String commitEmail() {
        return cursor.scalar("commitEmail", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean compositeIdentityEnforced() {
        return cursor.scalar("compositeIdentityEnforced", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contributedProjects(
            final Paging paging,
            final GitLabCurrentUserContributedProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "contributedProjects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "ProjectSort", filter.sort(), GitLabProjectSort::value),
                Argument.of("minAccessLevel", "AccessLevelEnum", filter.minAccessLevel(), GitLabAccessLevelEnum::value),
                Argument.of("includePersonal", TYPE_BOOLEAN, filter.includePersonal()),
                Argument.of("programmingLanguageName", TYPE_STRING, filter.programmingLanguageName()),
                Argument.of(PARAM_ACTIVE, TYPE_BOOLEAN, filter.active()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> contributedProjects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return contributedProjects(
                paging,
                GitLabCurrentUserContributedProjectsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R contributionCalendar(
            final Function<GitLabUserContributionCalendarSelector, R> selection) {
        return cursor.object(
                "contributionCalendar",
                child -> selection.apply(new GitLabUserContributionCalendarSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creditsUsage(
            final String namespacePath,
            final GitLabCurrentUserCreditsUsageFilter filter,
            final Function<GitLabSubscriptionUserCreditsUsageSelector, R> selection) {
        requireNonNull(namespacePath, PARAM_NAMESPACE_PATH);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "creditsUsage",
                child -> selection.apply(new GitLabSubscriptionUserCreditsUsageSelectorImpl(child)),
                Argument.of(PARAM_NAMESPACE_PATH, "ID!", namespacePath),
                Argument.of("startDate", "ISO8601Date", filter.startDate()),
                Argument.of("endDate", "ISO8601Date", filter.endDate()),
                Argument.of("flowTypes", TYPE_STRING_NON_NULL_LIST, filter.flowTypes()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creditsUsage(
            final String namespacePath, final Function<GitLabSubscriptionUserCreditsUsageSelector, R> selection) {
        return creditsUsage(
                namespacePath,
                GitLabCurrentUserCreditsUsageFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> customAttributes(
            final Function<GitLabCustomAttributeSelector, R> selection) {
        return cursor.list("customAttributes", child -> selection.apply(new GitLabCustomAttributeSelectorImpl(child)));
    }

    @Override
    public @Nullable String discord() {
        return cursor.scalar("discord", LeafType.STRING);
    }

    @Override
    public boolean duoChatAvailable() {
        return cursor.requiredScalar("duoChatAvailable", LeafType.BOOLEAN);
    }

    @Override
    public List<String> duoChatAvailableFeatures() {
        return cursor.requiredScalarList("duoChatAvailableFeatures", LeafType.STRING);
    }

    @Override
    public boolean duoClassicChatAvailable() {
        return cursor.requiredScalar("duoClassicChatAvailable", LeafType.BOOLEAN);
    }

    @Override
    public boolean duoCodeSuggestionsAvailable() {
        return cursor.requiredScalar("duoCodeSuggestionsAvailable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoStatus(
            final Function<GitLabUserDuoStatusSelector, R> selection) {
        return cursor.object("duoStatus", child -> selection.apply(new GitLabUserDuoStatusSelectorImpl(child)));
    }

    @Deprecated(since = "13.7")
    @Override
    public @Nullable String email() {
        return cursor.scalar("email", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> emails(
            final Paging paging, final Function<GitLabEmailSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "emails",
                child -> selection.apply(new GitLabEmailSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> events(
            final Paging paging,
            final GitLabCurrentUserEventsFilter filter,
            final Function<GitLabEventSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "events",
                child -> selection.apply(new GitLabEventSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_FILTER, "UserEventFilter", filter.filter(), GitLabUserEventFilter::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> events(
            final Paging paging, final Function<GitLabEventSelector, R> selection) {
        return events(paging, GitLabCurrentUserEventsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String github() {
        return cursor.scalar("github", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean gitpodEnabled() {
        return cursor.scalar("gitpodEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupCallouts(
            final Paging paging, final Function<GitLabUserGroupCalloutSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "groupCallouts",
                child -> selection.apply(new GitLabUserGroupCalloutSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Integer groupCount(final GitLabCurrentUserGroupCountFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "groupCount",
                LeafType.INT,
                Argument.of(ORGANIZATION_ID, TYPE_ORGANIZATIONS_ORGANIZATION_ID, filter.organizationId()));
    }

    @Override
    public @Nullable Integer groupCount() {
        return groupCount(GitLabCurrentUserGroupCountFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupMemberships(
            final Paging paging, final Function<GitLabGroupMemberSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "groupMemberships",
                child -> selection.apply(new GitLabGroupMemberSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging,
            final GitLabCurrentUserGroupsFilter filter,
            final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "groups",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "permissionScope", "GroupPermission", filter.permissionScope(), GitLabGroupPermission::value),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("soloOwned", TYPE_BOOLEAN, filter.soloOwned()),
                Argument.of(SORT, "GroupSort", filter.sort(), GitLabGroupSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging, final Function<GitLabGroupSelector, R> selection) {
        return groups(paging, GitLabCurrentUserGroupsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Boolean human() {
        return cursor.scalar("human", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ide(final Function<GitLabIdeSelector, R> selection) {
        return cursor.object("ide", child -> selection.apply(new GitLabIdeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> importSourceUsers(
            final Paging paging, final Function<GitLabImportSourceUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "importSourceUsers",
                child -> selection.apply(new GitLabImportSourceUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String jobTitle() {
        return cursor.scalar("jobTitle", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate lastActivityOn() {
        return cursor.scalar("lastActivityOn", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable String linkedin() {
        return cursor.scalar("linkedin", LeafType.STRING);
    }

    @Override
    public @Nullable String location() {
        return cursor.scalar("location", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mergeRequestSavedViews(
            final Paging paging, final Function<GitLabMergeRequestSavedViewSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "mergeRequestSavedViews",
                child -> selection.apply(new GitLabMergeRequestSavedViewSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> namespaceCommitEmails(
            final Paging paging, final Function<GitLabNamespaceCommitEmailSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "namespaceCommitEmails",
                child -> selection.apply(new GitLabNamespaceCommitEmailSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String organization() {
        return cursor.scalar("organization", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging,
            final GitLabCurrentUserOrganizationsFilter filter,
            final Function<GitLabOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "organizations",
                child -> selection.apply(new GitLabOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("excludeDefault", TYPE_BOOLEAN, filter.excludeDefault()),
                Argument.of(PARAM_STATE, "OrganizationState", filter.state(), GitLabOrganizationState::value),
                Argument.of("soloOwned", TYPE_BOOLEAN, filter.soloOwned()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging, final Function<GitLabOrganizationSelector, R> selection) {
        return organizations(
                paging, GitLabCurrentUserOrganizationsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> personalAccessTokens(
            final Paging paging,
            final GitLabCurrentUserPersonalAccessTokensFilter filter,
            final Function<GitLabPersonalAccessTokenSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "personalAccessTokens",
                child -> selection.apply(new GitLabPersonalAccessTokenSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ID, "PersonalAccessTokenID", filter.id()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "AccessTokenSort", filter.sort(), GitLabAccessTokenSort::value),
                Argument.of(PARAM_STATE, "AccessTokenState", filter.state(), GitLabAccessTokenState::value),
                Argument.of("revoked", TYPE_BOOLEAN, filter.revoked()),
                Argument.of("expiresBefore", "Date", filter.expiresBefore()),
                Argument.of("expiresAfter", "Date", filter.expiresAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of("lastUsedBefore", TYPE_TIME, filter.lastUsedBefore()),
                Argument.of("lastUsedAfter", TYPE_TIME, filter.lastUsedAfter()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> personalAccessTokens(
            final Paging paging, final Function<GitLabPersonalAccessTokenSelector, R> selection) {
        return personalAccessTokens(
                paging,
                GitLabCurrentUserPersonalAccessTokensFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable String preferencesGitpodPath() {
        return cursor.scalar("preferencesGitpodPath", LeafType.STRING);
    }

    @Override
    public @Nullable String profileEnableGitpodPath() {
        return cursor.scalar("profileEnableGitpodPath", LeafType.STRING);
    }

    @Override
    public @Nullable Integer projectCount(final GitLabCurrentUserProjectCountFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "projectCount",
                LeafType.INT,
                Argument.of(ORGANIZATION_ID, TYPE_ORGANIZATIONS_ORGANIZATION_ID, filter.organizationId()));
    }

    @Override
    public @Nullable Integer projectCount() {
        return projectCount(GitLabCurrentUserProjectCountFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectMemberships(
            final Paging paging, final Function<GitLabProjectMemberSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "projectMemberships",
                child -> selection.apply(new GitLabProjectMemberSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String pronouns() {
        return cursor.scalar("pronouns", LeafType.STRING);
    }

    @Override
    public @Nullable String publicEmail() {
        return cursor.scalar("publicEmail", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> recentlyViewedIssues(final Function<GitLabIssueSelector, R> selection) {
        return cursor.list("recentlyViewedIssues", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> recentlyViewedItems(
            final Function<GitLabRecentlyViewedItemSelector, R> selection) {
        return cursor.list(
                "recentlyViewedItems", child -> selection.apply(new GitLabRecentlyViewedItemSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> recentlyViewedMergeRequests(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.list(
                "recentlyViewedMergeRequests", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> reviewRequestedMergeRequests(
            final Paging paging,
            final GitLabCurrentUserReviewRequestedMergeRequestsFilter filter,
            final Function<GitLabMergeRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "reviewRequestedMergeRequests",
                child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        IN,
                        TYPE_ISSUABLE_SEARCHABLE_FIELD_NON_NULL_LIST,
                        filter.in(),
                        GitLabIssuableSearchableField::value),
                Argument.of(APPROVER, TYPE_STRING_NON_NULL_LIST, filter.approver()),
                Argument.of(APPROVED_BY, TYPE_STRING_NON_NULL_LIST, filter.approvedBy()),
                Argument.of(RELEASE_TAG, TYPE_STRING, filter.releaseTag()),
                Argument.of(IIDS, TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of(MERGED_BY, TYPE_STRING, filter.mergedBy()),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        OR,
                        TYPE_UNIONED_MERGE_REQUEST_FILTER_INPUT,
                        filter.or(),
                        GitLabUnionedMergeRequestFilterInput::toVariable),
                Argument.of(SOURCE_BRANCHES, TYPE_STRING_NON_NULL_LIST, filter.sourceBranches()),
                Argument.of(TARGET_BRANCHES, TYPE_STRING_NON_NULL_LIST, filter.targetBranches()),
                Argument.of(PARAM_STATE, TYPE_MERGE_REQUEST_STATE, filter.state(), GitLabMergeRequestState::value),
                Argument.of(DRAFT, TYPE_BOOLEAN, filter.draft()),
                Argument.of(BLOB_PATH, TYPE_STRING, filter.blobPath()),
                Argument.of(CLOSED_AFTER, TYPE_TIME, filter.closedAfter()),
                Argument.of(CLOSED_BEFORE, TYPE_TIME, filter.closedBefore()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(DEPLOYED_AFTER, TYPE_TIME, filter.deployedAfter()),
                Argument.of(DEPLOYED_BEFORE, TYPE_TIME, filter.deployedBefore()),
                Argument.of(DEPLOYMENT_ID, TYPE_STRING, filter.deploymentId()),
                Argument.of(ENVIRONMENT_NAME, TYPE_STRING, filter.environmentName()),
                Argument.of(UPDATED_AFTER, TYPE_TIME, filter.updatedAfter()),
                Argument.of(UPDATED_BEFORE, TYPE_TIME, filter.updatedBefore()),
                Argument.of(IGNORED_REVIEWER_USERNAME, TYPE_STRING, filter.ignoredReviewerUsername()),
                Argument.of(LABEL_NAME, TYPE_STRING_LIST, filter.labelName()),
                Argument.of(LABELS, TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of(MERGED_AFTER, TYPE_TIME, filter.mergedAfter()),
                Argument.of(MERGED_BEFORE, TYPE_TIME, filter.mergedBefore()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(
                        MILESTONE_WILDCARD_ID,
                        TYPE_MILESTONE_WILDCARD_ID,
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of(
                        REVIEW_STATE,
                        TYPE_MERGE_REQUEST_REVIEW_STATE,
                        filter.reviewState(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(
                        REVIEW_STATES,
                        TYPE_MERGE_REQUEST_REVIEW_STATE_NON_NULL_LIST,
                        filter.reviewStates(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(SUBSCRIBED, TYPE_SUBSCRIPTION_STATUS, filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        NOT,
                        TYPE_MERGE_REQUESTS_RESOLVER_NEGATED_PARAMS,
                        filter.not(),
                        GitLabMergeRequestsResolverNegatedParams::toVariable),
                Argument.of(SORT, TYPE_MERGE_REQUEST_SORT, filter.sort(), GitLabMergeRequestSort::value),
                Argument.of(GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of(PROJECT_PATH, TYPE_STRING, filter.projectPath()),
                Argument.of(PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of(AUTHOR_USERNAME, TYPE_STRING, filter.authorUsername()),
                Argument.of("assigneeUsername", TYPE_STRING, filter.assigneeUsername()),
                Argument.of(ASSIGNEE_USERNAMES, TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        ASSIGNEE_WILDCARD_ID,
                        TYPE_ASSIGNEE_WILDCARD_ID,
                        filter.assigneeWildcardId(),
                        GitLabAssigneeWildcardId::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewRequestedMergeRequests(
            final Paging paging, final Function<GitLabMergeRequestSelector, R> selection) {
        return reviewRequestedMergeRequests(
                paging,
                GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> runners(
            final Paging paging,
            final GitLabCurrentUserRunnersFilter filter,
            final Function<GitLabCiRunnerSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "runners",
                child -> selection.apply(new GitLabCiRunnerSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ACTIVE, TYPE_BOOLEAN, filter.active()),
                Argument.of("paused", TYPE_BOOLEAN, filter.paused()),
                Argument.of("status", "CiRunnerStatus", filter.status(), GitLabCiRunnerStatus::value),
                Argument.of(PARAM_TYPE, "CiRunnerType", filter.type(), GitLabCiRunnerType::value),
                Argument.of("tagList", TYPE_STRING_NON_NULL_LIST, filter.tagList()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "CiRunnerSort", filter.sort(), GitLabCiRunnerSort::value),
                Argument.of(
                        "upgradeStatus",
                        "CiRunnerUpgradeStatus",
                        filter.upgradeStatus(),
                        GitLabCiRunnerUpgradeStatus::value),
                Argument.of("creatorId", "UserID", filter.creatorId()),
                Argument.of("creatorUsername", TYPE_STRING, filter.creatorUsername()),
                Argument.of("versionPrefix", TYPE_STRING, filter.versionPrefix()),
                Argument.of("ownerFullPath", TYPE_STRING, filter.ownerFullPath()),
                Argument.of("assignableToProjectPath", "ID", filter.assignableToProjectPath()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> runners(
            final Paging paging, final Function<GitLabCiRunnerSelector, R> selection) {
        return runners(paging, GitLabCurrentUserRunnersFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> savedReplies(
            final Paging paging, final Function<GitLabSavedReplySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "savedReplies",
                child -> selection.apply(new GitLabSavedReplySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R savedReply(
            final String id, final Function<GitLabSavedReplySelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "savedReply",
                child -> selection.apply(new GitLabSavedReplySelectorImpl(child)),
                Argument.of(PARAM_ID, "UsersSavedReplyID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> snippets(
            final Paging paging,
            final GitLabCurrentUserSnippetsFilter filter,
            final Function<GitLabSnippetSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "snippets",
                child -> selection.apply(new GitLabSnippetSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[SnippetID!]", filter.ids()),
                Argument.of(
                        "visibility", "VisibilityScopesEnum", filter.visibility(), GitLabVisibilityScopesEnum::value),
                Argument.of(PARAM_TYPE, "TypeEnum", filter.type(), GitLabTypeEnum::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> snippets(
            final Paging paging, final Function<GitLabSnippetSelector, R> selection) {
        return snippets(paging, GitLabCurrentUserSnippetsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> starredProjects(
            final Paging paging,
            final GitLabCurrentUserStarredProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "starredProjects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(PARAM_ACTIVE, TYPE_BOOLEAN, filter.active()),
                Argument.of(SORT, "ProjectSort", filter.sort(), GitLabProjectSort::value),
                Argument.of("minAccessLevel", "AccessLevelEnum", filter.minAccessLevel(), GitLabAccessLevelEnum::value),
                Argument.of("programmingLanguageName", TYPE_STRING, filter.programmingLanguageName()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> starredProjects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return starredProjects(
                paging, GitLabCurrentUserStarredProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public GitLabUserState state() {
        return cursor.requiredScalar(PARAM_STATE, LeafType.ofEnum(GitLabUserState::of, GitLabUserState.ACTIVE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R status(final Function<GitLabUserStatusSelector, R> selection) {
        return cursor.object("status", child -> selection.apply(new GitLabUserStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelogs(
            final Paging paging,
            final GitLabCurrentUserTimelogsFilter filter,
            final Function<GitLabTimelogSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "timelogs",
                child -> selection.apply(new GitLabTimelogSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("startDate", TYPE_TIME, filter.startDate()),
                Argument.of("endDate", TYPE_TIME, filter.endDate()),
                Argument.of("startTime", TYPE_TIME, filter.startTime()),
                Argument.of("endTime", TYPE_TIME, filter.endTime()),
                Argument.of(PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of("username", TYPE_STRING, filter.username()),
                Argument.of(SORT, "TimelogSort", filter.sort(), GitLabTimelogSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelogs(
            final Paging paging, final Function<GitLabTimelogSelector, R> selection) {
        return timelogs(paging, GitLabCurrentUserTimelogsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> todos(
            final Paging paging,
            final GitLabCurrentUserTodosFilter filter,
            final Function<GitLabTodoSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "todos",
                child -> selection.apply(new GitLabTodoSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("action", "[TodoActionEnum!]", filter.action(), GitLabTodoActionEnum::value),
                Argument.of("authorId", TYPE_ID_NON_NULL_LIST, filter.authorId()),
                Argument.of(PROJECT_ID, TYPE_ID_NON_NULL_LIST, filter.projectId()),
                Argument.of(GROUP_ID, TYPE_ID_NON_NULL_LIST, filter.groupId()),
                Argument.of(PARAM_STATE, "[TodoStateEnum!]", filter.state(), GitLabTodoStateEnum::value),
                Argument.of("isSnoozed", TYPE_BOOLEAN, filter.isSnoozed()),
                Argument.of(PARAM_TYPE, "[TodoTargetEnum!]", filter.type(), GitLabTodoTargetEnum::value),
                Argument.of(SORT, "TodoSort", filter.sort(), GitLabTodoSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> todos(
            final Paging paging, final Function<GitLabTodoSelector, R> selection) {
        return todos(paging, GitLabCurrentUserTodosFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String twitter() {
        return cursor.scalar("twitter", LeafType.STRING);
    }

    @Override
    public GitLabUserType type() {
        return cursor.requiredScalar(PARAM_TYPE, LeafType.ofEnum(GitLabUserType::of, GitLabUserType.HUMAN));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userAchievements(
            final Paging paging,
            final GitLabCurrentUserUserAchievementsFilter filter,
            final Function<GitLabUserAchievementSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "userAchievements",
                child -> selection.apply(new GitLabUserAchievementSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("includeHidden", TYPE_BOOLEAN, filter.includeHidden()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userAchievements(
            final Paging paging, final Function<GitLabUserAchievementSelector, R> selection) {
        return userAchievements(
                paging, GitLabCurrentUserUserAchievementsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(final Function<GitLabUserPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabUserPermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R userPreferences(
            final Function<GitLabUserPreferencesSelector, R> selection) {
        return cursor.object("userPreferences", child -> selection.apply(new GitLabUserPreferencesSelectorImpl(child)));
    }

    @Override
    public String username() {
        return cursor.requiredScalar("username", LeafType.STRING);
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItemPreferences(
            final String namespacePath,
            final GitLabCurrentUserWorkItemPreferencesFilter filter,
            final Function<GitLabWorkItemTypesUserPreferenceSelector, R> selection) {
        requireNonNull(namespacePath, PARAM_NAMESPACE_PATH);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "workItemPreferences",
                child -> selection.apply(new GitLabWorkItemTypesUserPreferenceSelectorImpl(child)),
                Argument.of(PARAM_NAMESPACE_PATH, "ID!", namespacePath),
                Argument.of("workItemTypeId", "WorkItemsTypeID", filter.workItemTypeId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItemPreferences(
            final String namespacePath, final Function<GitLabWorkItemTypesUserPreferenceSelector, R> selection) {
        return workItemPreferences(
                namespacePath,
                GitLabCurrentUserWorkItemPreferencesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItems(
            final Paging paging,
            final GitLabCurrentUserWorkItemsFilter filter,
            final Function<GitLabWorkItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItems",
                child -> selection.apply(new GitLabWorkItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        IN,
                        TYPE_ISSUABLE_SEARCHABLE_FIELD_NON_NULL_LIST,
                        filter.in(),
                        GitLabIssuableSearchableField::value),
                Argument.of(IDS, "[WorkItemID!]", filter.ids()),
                Argument.of(AUTHOR_USERNAME, TYPE_STRING, filter.authorUsername()),
                Argument.of("confidential", TYPE_BOOLEAN, filter.confidential()),
                Argument.of(ASSIGNEE_USERNAMES, TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        ASSIGNEE_WILDCARD_ID,
                        TYPE_ASSIGNEE_WILDCARD_ID,
                        filter.assigneeWildcardId(),
                        GitLabAssigneeWildcardId::value),
                Argument.of(LABEL_NAME, TYPE_STRING_NON_NULL_LIST, filter.labelName()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING_NON_NULL_LIST, filter.milestoneTitle()),
                Argument.of(
                        MILESTONE_WILDCARD_ID,
                        TYPE_MILESTONE_WILDCARD_ID,
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(IIDS, TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of(PARAM_STATE, "IssuableState", filter.state(), GitLabIssuableState::value),
                Argument.of("types", "[IssueType!]", filter.types(), GitLabIssueType::value),
                Argument.of("workItemTypeIds", "[WorkItemsTypeID!]", filter.workItemTypeIds()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(UPDATED_BEFORE, TYPE_TIME, filter.updatedBefore()),
                Argument.of(UPDATED_AFTER, TYPE_TIME, filter.updatedAfter()),
                Argument.of("dueBefore", TYPE_TIME, filter.dueBefore()),
                Argument.of("dueAfter", TYPE_TIME, filter.dueAfter()),
                Argument.of(CLOSED_BEFORE, TYPE_TIME, filter.closedBefore()),
                Argument.of(CLOSED_AFTER, TYPE_TIME, filter.closedAfter()),
                Argument.of(
                        "relativeDateFilters",
                        "WorkItemRelativeDateFiltersInput",
                        filter.relativeDateFilters(),
                        GitLabWorkItemRelativeDateFiltersInput::toVariable),
                Argument.of(SUBSCRIBED, TYPE_SUBSCRIPTION_STATUS, filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        NOT, "NegatedWorkItemFilterInput", filter.not(), GitLabNegatedWorkItemFilterInput::toVariable),
                Argument.of(
                        OR, "UnionedWorkItemFilterInput", filter.or(), GitLabUnionedWorkItemFilterInput::toVariable),
                Argument.of(
                        "hierarchyFilters",
                        "HierarchyFilterInput",
                        filter.hierarchyFilters(),
                        GitLabHierarchyFilterInput::toVariable),
                Argument.of("parentIds", "[WorkItemID!]", filter.parentIds()),
                Argument.of(
                        "parentWildcardId",
                        "WorkItemParentWildcardId",
                        filter.parentWildcardId(),
                        GitLabWorkItemParentWildcardId::value),
                Argument.of("includeDescendantWorkItems", TYPE_BOOLEAN, filter.includeDescendantWorkItems()),
                Argument.of(RELEASE_TAG, TYPE_STRING_NON_NULL_LIST, filter.releaseTag()),
                Argument.of(
                        "releaseTagWildcardId",
                        "ReleaseTagWildcardId",
                        filter.releaseTagWildcardId(),
                        GitLabReleaseTagWildcardId::value),
                Argument.of("crmContactId", TYPE_STRING, filter.crmContactId()),
                Argument.of("crmOrganizationId", TYPE_STRING, filter.crmOrganizationId()),
                Argument.of(SORT, "WorkItemSort", filter.sort(), GitLabWorkItemSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItems(
            final Paging paging, final Function<GitLabWorkItemSelector, R> selection) {
        return workItems(
                paging, GitLabCurrentUserWorkItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> workspaces(
            final Paging paging,
            final GitLabCurrentUserWorkspacesFilter filter,
            final Function<GitLabWorkspaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workspaces",
                child -> selection.apply(new GitLabWorkspaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[RemoteDevelopmentWorkspaceID!]", filter.ids()),
                Argument.of("projectIds", "[ProjectID!]", filter.projectIds()),
                Argument.of("actualStates", TYPE_STRING_NON_NULL_LIST, filter.actualStates()),
                Argument.of("agentIds", "[ClustersAgentID!]", filter.agentIds()),
                Argument.of("includeActualStates", TYPE_STRING_NON_NULL_LIST, filter.includeActualStates()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workspaces(
            final Paging paging, final Function<GitLabWorkspaceSelector, R> selection) {
        return workspaces(
                paging, GitLabCurrentUserWorkspacesFilterBuilder.builder().build(), selection);
    }
}
