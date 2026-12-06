package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIdeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantAssignedMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantAssignedMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantAuthoredMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantAuthoredMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantContributedProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantContributedProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantEventsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantGroupCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantGroupCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantGroupsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantOrganizationsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantPersonalAccessTokensFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantProjectCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantProjectCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantSnippetsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantSnippetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantStarredProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantStarredProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantTimelogsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantTimelogsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantTodosFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantUserAchievementsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantUserAchievementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantWorkspacesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantWorkspacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsResolverNegatedParams;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedMergeRequestFilterInput;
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
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestParticipantSelectorImpl implements GitLabMergeRequestParticipantSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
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
    private static final String TYPE_ID_NON_NULL_LIST = "[ID!]";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_ACTIVE = "active";
    private static final String PARAM_FILTER = "filter";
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
    private static final String PARAM_ID = "id";
    private static final String PARAM_TYPE = "type";

    private final Cursor cursor;

    GitLabMergeRequestParticipantSelectorImpl(final Cursor cursor) {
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
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> assignedMergeRequests(
            final Paging paging,
            final GitLabMergeRequestParticipantAssignedMergeRequestsFilter filter,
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
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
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
                GitLabMergeRequestParticipantAssignedMergeRequestsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> authoredMergeRequests(
            final Paging paging,
            final GitLabMergeRequestParticipantAuthoredMergeRequestsFilter filter,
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
                Argument.of("assigneeUsernames", TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        "assigneeWildcardId",
                        "AssigneeWildcardId",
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
                GitLabMergeRequestParticipantAuthoredMergeRequestsFilterBuilder.builder()
                        .build(),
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
            final GitLabMergeRequestParticipantContributedProjectsFilter filter,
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
                GitLabMergeRequestParticipantContributedProjectsFilterBuilder.builder()
                        .build(),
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
    public <R extends @Nullable Object> List<R> customAttributes(
            final Function<GitLabCustomAttributeSelector, R> selection) {
        return cursor.list("customAttributes", child -> selection.apply(new GitLabCustomAttributeSelectorImpl(child)));
    }

    @Override
    public @Nullable String discord() {
        return cursor.scalar("discord", LeafType.STRING);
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
            final GitLabMergeRequestParticipantEventsFilter filter,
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
        return events(
                paging,
                GitLabMergeRequestParticipantEventsFilterBuilder.builder().build(),
                selection);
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
    public @Nullable Integer groupCount(final GitLabMergeRequestParticipantGroupCountFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "groupCount",
                LeafType.INT,
                Argument.of("organizationId", "OrganizationsOrganizationID", filter.organizationId()));
    }

    @Override
    public @Nullable Integer groupCount() {
        return groupCount(
                GitLabMergeRequestParticipantGroupCountFilterBuilder.builder().build());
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
            final GitLabMergeRequestParticipantGroupsFilter filter,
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
        return groups(
                paging,
                GitLabMergeRequestParticipantGroupsFilterBuilder.builder().build(),
                selection);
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
    public <R extends @Nullable Object> @Nullable R mergeRequestInteraction(
            final Function<GitLabUserMergeRequestInteractionSelector, R> selection) {
        return cursor.object(
                "mergeRequestInteraction",
                child -> selection.apply(new GitLabUserMergeRequestInteractionSelectorImpl(child)));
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
            final GitLabMergeRequestParticipantOrganizationsFilter filter,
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
                paging,
                GitLabMergeRequestParticipantOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> personalAccessTokens(
            final Paging paging,
            final GitLabMergeRequestParticipantPersonalAccessTokensFilter filter,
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
                GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder.builder()
                        .build(),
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
    public @Nullable Integer projectCount(final GitLabMergeRequestParticipantProjectCountFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "projectCount",
                LeafType.INT,
                Argument.of("organizationId", "OrganizationsOrganizationID", filter.organizationId()));
    }

    @Override
    public @Nullable Integer projectCount() {
        return projectCount(
                GitLabMergeRequestParticipantProjectCountFilterBuilder.builder().build());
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
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> reviewRequestedMergeRequests(
            final Paging paging,
            final GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilter filter,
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
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
                Argument.of("assigneeUsername", TYPE_STRING, filter.assigneeUsername()),
                Argument.of("assigneeUsernames", TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        "assigneeWildcardId",
                        "AssigneeWildcardId",
                        filter.assigneeWildcardId(),
                        GitLabAssigneeWildcardId::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewRequestedMergeRequests(
            final Paging paging, final Function<GitLabMergeRequestSelector, R> selection) {
        return reviewRequestedMergeRequests(
                paging,
                GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilterBuilder.builder()
                        .build(),
                selection);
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
            final GitLabMergeRequestParticipantSnippetsFilter filter,
            final Function<GitLabSnippetSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "snippets",
                child -> selection.apply(new GitLabSnippetSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("ids", "[SnippetID!]", filter.ids()),
                Argument.of(
                        "visibility", "VisibilityScopesEnum", filter.visibility(), GitLabVisibilityScopesEnum::value),
                Argument.of(PARAM_TYPE, "TypeEnum", filter.type(), GitLabTypeEnum::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> snippets(
            final Paging paging, final Function<GitLabSnippetSelector, R> selection) {
        return snippets(
                paging,
                GitLabMergeRequestParticipantSnippetsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> starredProjects(
            final Paging paging,
            final GitLabMergeRequestParticipantStarredProjectsFilter filter,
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
                paging,
                GitLabMergeRequestParticipantStarredProjectsFilterBuilder.builder()
                        .build(),
                selection);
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
            final GitLabMergeRequestParticipantTimelogsFilter filter,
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
        return timelogs(
                paging,
                GitLabMergeRequestParticipantTimelogsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> todos(
            final Paging paging,
            final GitLabMergeRequestParticipantTodosFilter filter,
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
        return todos(
                paging,
                GitLabMergeRequestParticipantTodosFilterBuilder.builder().build(),
                selection);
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
            final GitLabMergeRequestParticipantUserAchievementsFilter filter,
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
                paging,
                GitLabMergeRequestParticipantUserAchievementsFilterBuilder.builder()
                        .build(),
                selection);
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
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> workspaces(
            final Paging paging,
            final GitLabMergeRequestParticipantWorkspacesFilter filter,
            final Function<GitLabWorkspaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workspaces",
                child -> selection.apply(new GitLabWorkspaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("ids", "[RemoteDevelopmentWorkspaceID!]", filter.ids()),
                Argument.of("projectIds", "[ProjectID!]", filter.projectIds()),
                Argument.of("actualStates", TYPE_STRING_NON_NULL_LIST, filter.actualStates()),
                Argument.of("agentIds", "[ClustersAgentID!]", filter.agentIds()),
                Argument.of("includeActualStates", TYPE_STRING_NON_NULL_LIST, filter.includeActualStates()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workspaces(
            final Paging paging, final Function<GitLabWorkspaceSelector, R> selection) {
        return workspaces(
                paging,
                GitLabMergeRequestParticipantWorkspacesFilterBuilder.builder().build(),
                selection);
    }
}
