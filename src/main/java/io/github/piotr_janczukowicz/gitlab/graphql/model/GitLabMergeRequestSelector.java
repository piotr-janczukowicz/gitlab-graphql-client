package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMergeRequestSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R agentPresence(
            Function<GitLabDuoWorkflowAgentPresenceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiSuggestedReviewers(
            Paging paging, Function<GitLabAiSuggestedReviewerSelector, R> selection);

    @Nullable Boolean allowCollaboration();

    boolean allowsMultipleAssignees();

    boolean allowsMultipleReviewers();

    <R extends @Nullable Object> R approvalState(Function<GitLabMergeRequestApprovalStateSelector, R> selection);

    @Nullable Integer approvalsLeft();

    @Nullable Integer approvalsRequired();

    boolean approved();

    <R extends @Nullable Object> Connection<R> approvedBy(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> assignees(
            Paging paging, Function<GitLabMergeRequestAssigneeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R author(Function<GitLabMergeRequestAuthorSelector, R> selection);

    boolean autoMergeEnabled();

    @Nullable String autoMergeStrategy();

    List<String> availableAutoMergeStrategies();

    <R extends @Nullable Object> List<R> availableQuickActions(Function<GitLabQuickActionCommandSelector, R> selection);

    <R extends @Nullable Object> Connection<R> awardEmoji(
            Paging paging, Function<GitLabAwardEmojiSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R blockingMergeRequests(
            Function<GitLabBlockingMergeRequestsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> changeRequesters(
            Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable Instant closedAt();

    <R extends @Nullable Object> @Nullable R codequalityReportsComparer(
            Function<GitLabCodequalityReportsComparerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable Integer commitCount();

    <R extends @Nullable Object> Connection<R> commits(Paging paging, Function<GitLabCommitSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commitsWithoutMergeCommits(
            Paging paging, Function<GitLabCommitSelector, R> selection);

    <R extends @Nullable Object> Connection<R> committers(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> conflictFiles(
            Paging paging, Function<GitLabMergeRequestConflictSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabMergeRequestConflictStatus conflictStatus();

    boolean conflicts();

    Instant createdAt();

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, GitLabMergeRequestCurrentUserTodosFilter filter, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, Function<GitLabTodoSelector, R> selection);

    @Nullable String defaultMergeCommitMessage();

    @Nullable String defaultSquashCommitMessage();

    @Nullable String description();

    @Nullable String descriptionHtml();

    @Nullable GitLabDetailedMergeStatus detailedMergeStatus();

    @Nullable String diffHeadSha();

    <R extends @Nullable Object> @Nullable R diffRefs(Function<GitLabDiffRefsSelector, R> selection);

    <R extends @Nullable Object> List<R> diffStats(
            GitLabMergeRequestDiffStatsFilter filter, Function<GitLabDiffStatsSelector, R> selection);

    <R extends @Nullable Object> List<R> diffStats(Function<GitLabDiffStatsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R diffStatsSummary(Function<GitLabDiffStatsSummarySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> diffs(
            Paging paging, GitLabMergeRequestDiffsFilter filter, Function<GitLabDiffSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> diffs(Paging paging, Function<GitLabDiffSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean diffsOverflow();

    boolean discussionLocked();

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> discussionsWithActivity(
            Paging paging,
            GitLabMergeRequestDiscussionsWithActivityFilter filter,
            Function<GitLabDiscussionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> discussionsWithActivity(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    boolean divergedFromTargetBranch();

    int downvotes();

    boolean draft();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoDependencyBumpBreakingChangesAvailable();

    <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            Paging paging,
            GitLabMergeRequestDuoWorkflowLinksFilter filter,
            Function<GitLabDuoWorkflowMergeRequestLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            Paging paging, Function<GitLabDuoWorkflowMergeRequestLinkSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflows(
            Paging paging, Function<GitLabDuoWorkflowSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R findingReportsComparer(
            GitLabComparableSecurityReportType reportType,
            GitLabMergeRequestFindingReportsComparerFilter filter,
            Function<GitLabFindingReportsComparerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R findingReportsComparer(
            GitLabComparableSecurityReportType reportType, Function<GitLabFindingReportsComparerSelector, R> selection);

    @Nullable Boolean forceRemoveSourceBranch();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer groupedApprovalsLeft();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer groupedApprovalsRequired();

    boolean hasCi();

    boolean hasSecurityReports();

    <R extends @Nullable Object> @Nullable R headPipeline(Function<GitLabPipelineSelector, R> selection);

    @Nullable Boolean hidden();

    @Nullable String humanTimeEstimate();

    @Nullable String humanTotalTimeSpent();

    String id();

    String iid();

    @Nullable String inProgressMergeCommitSha();

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitLabLabelSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.2")
    <R extends @Nullable Object> List<R> linkedWorkItems(
            GitLabMergeRequestLinkedWorkItemsFilter filter,
            Function<GitLabMergeRequestLinkedWorkItemSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.2")
    <R extends @Nullable Object> List<R> linkedWorkItems(
            Function<GitLabMergeRequestLinkedWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int lockVersion();

    @Nullable Instant mergeAfter();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant mergeBefore();

    @Nullable String mergeCommitSha();

    @Nullable String mergeError();

    boolean mergeOngoing();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergePipeline(Function<GitLabPipelineSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> mergeRequestDiffs(
            Paging paging, Function<GitLabMergeRequestDiffSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeSource(Function<GitLabMergeRequestMergeSourceSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "14.0")
    @Nullable String mergeStatus();

    @Nullable GitLabMergeStatus mergeStatusEnum();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeTrainCar(Function<GitLabMergeTrainCarSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.4")
    @Nullable Integer mergeTrainIndex();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.4")
    @Nullable Integer mergeTrainsCount();

    <R extends @Nullable Object> @Nullable R mergeUser(Function<GitLabUserCoreSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.11")
    @Nullable Boolean mergeWhenPipelineSucceeds();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> mergeabilityChecks(
            Function<GitLabMergeRequestMergeabilityCheckSelector, R> selection);

    boolean mergeable();

    @Nullable Boolean mergeableDiscussionsState();

    @Nullable Instant mergedAt();

    <R extends @Nullable Object> @Nullable R milestone(Function<GitLabMilestoneSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabMergeRequestNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> participants(
            Paging paging, Function<GitLabMergeRequestParticipantSelector, R> selection);

    <R extends @Nullable Object> List<R> pipelineCreationRequests(
            Function<GitLabCiPipelineCreationRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelines(
            Paging paging, GitLabMergeRequestPipelinesFilter filter, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelines(Paging paging, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> List<R> policiesOverridingApprovalSettings(
            Function<GitLabPolicyApprovalSettingsOverrideSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> policyBypassStatuses(Function<GitLabPolicyBypassStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R policyViolations(
            Function<GitLabPolicyViolationDetailsSelector, R> selection);

    @Nullable Instant preparedAt();

    boolean preparing();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    int projectId();

    @Nullable String rebaseCommitSha();

    boolean rebaseInProgress();

    String reference(GitLabMergeRequestReferenceFilter filter);

    String reference();

    @Nullable Integer resolvableDiscussionsCount();

    @Nullable Integer resolvedDiscussionsCount();

    <R extends @Nullable Object> Connection<R> resourceLabelEvents(
            Paging paging,
            GitLabMergeRequestResourceLabelEventsFilter filter,
            Function<GitLabMergeRequestResourceLabelEventSelector, R> selection);

    <R extends @Nullable Object> Connection<R> resourceLabelEvents(
            Paging paging, Function<GitLabMergeRequestResourceLabelEventSelector, R> selection);

    @Nullable Boolean retargeted();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> reviewDiscussions(
            String reviewId, Paging paging, Function<GitLabDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reviewers(
            Paging paging, Function<GitLabMergeRequestReviewerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R riskAssessment(
            Function<GitLabMergeRequestRiskAssessmentSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.11")
    @Nullable Boolean securityAutoFix();

    boolean securityReportsUpToDateOnTargetBranch();

    boolean shouldBeRebased();

    @Nullable Boolean shouldRemoveSourceBranch();

    String sourceBranch();

    boolean sourceBranchExists();

    boolean sourceBranchProtected();

    <R extends @Nullable Object> @Nullable R sourceProject(Function<GitLabProjectSelector, R> selection);

    @Nullable Integer sourceProjectId();

    boolean squash();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String squashCommitMessage();

    boolean squashOnMerge();

    boolean squashReadOnly();

    <R extends @Nullable Object> List<R> stack(Function<GitLabMergeRequestSelector, R> selection);

    GitLabMergeRequestState state();

    boolean subscribed();

    <R extends @Nullable Object> @Nullable R suggestedReviewers(
            Function<GitLabSuggestedReviewersTypeSelector, R> selection);

    boolean supportsLockOnMerge();

    String targetBranch();

    boolean targetBranchExists();

    @Nullable String targetBranchPath();

    <R extends @Nullable Object> R targetProject(Function<GitLabProjectSelector, R> selection);

    int targetProjectId();

    <R extends @Nullable Object> R taskCompletionStatus(Function<GitLabTaskCompletionStatusSelector, R> selection);

    int timeEstimate();

    @Nullable Integer timeToMerge();

    <R extends @Nullable Object> Connection<R> timelogs(Paging paging, Function<GitLabTimelogSelector, R> selection);

    String title();

    @Nullable String titleHtml();

    int totalTimeSpent();

    Instant updatedAt();

    int upvotes();

    @Nullable Integer userDiscussionsCount();

    @Nullable Integer userNotesCount();

    <R extends @Nullable Object> R userPermissions(Function<GitLabMergeRequestPermissionsSelector, R> selection);

    String webPath();

    @Nullable String webUrl();

    <R extends @Nullable Object> Connection<R> workItemRelations(
            Paging paging,
            GitLabMergeRequestWorkItemRelationsFilter filter,
            Function<GitLabMergeRequestWorkItemRelationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItemRelations(
            Paging paging, Function<GitLabMergeRequestWorkItemRelationSelector, R> selection);
}
