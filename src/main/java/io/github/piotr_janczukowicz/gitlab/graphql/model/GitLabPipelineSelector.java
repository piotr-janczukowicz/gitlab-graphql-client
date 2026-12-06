package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPipelineSelector {

    boolean active();

    @Nullable String beforeSha();

    boolean cancelable();

    boolean child();

    <R extends @Nullable Object> @Nullable R codeQualityReportSummary(
            Function<GitLabCodeQualityReportSummarySelector, R> selection);

    <R extends @Nullable Object> Connection<R> codeQualityReports(
            Paging paging, Function<GitLabCodeQualityDegradationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    @Nullable String commitAuthorGravatar();

    @Nullable String commitAuthorName();

    @Nullable String commitPath();

    @Nullable String commitTitle();

    @Nullable Instant committedAt();

    boolean complete();

    @Nullable Double computeMinutes();

    @Nullable GitLabPipelineConfigSourceEnum configSource();

    @Nullable Double coverage();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R dastProfile(Function<GitLabDastProfileSelector, R> selection);

    <R extends @Nullable Object> R detailedStatus(Function<GitLabDetailedStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> downstream(Paging paging, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            Paging paging,
            GitLabPipelineDuoWorkflowLinksFilter filter,
            Function<GitLabDuoWorkflowPipelineLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            Paging paging, Function<GitLabDuoWorkflowPipelineLinkSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflows(
            Paging paging, Function<GitLabDuoWorkflowSelector, R> selection);

    @Nullable Integer duration();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R enabledPartialSecurityScans(
            Function<GitLabEnabledSecurityScansSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R enabledSecurityScans(Function<GitLabEnabledSecurityScansSelector, R> selection);

    <R extends @Nullable Object> Connection<R> errorMessages(
            Paging paging, Function<GitLabPipelineMessageSelector, R> selection);

    int failedJobsCount();

    @Nullable String failureReason();

    @Nullable Instant finishedAt();

    boolean hasManualActions();

    boolean hasScheduledActions();

    String id();

    String iid();

    <R extends @Nullable Object> @Nullable R job(
            GitLabPipelineJobFilter filter, Function<GitLabCiJobSelector, R> selection);

    <R extends @Nullable Object> @Nullable R job(Function<GitLabCiJobSelector, R> selection);

    <R extends @Nullable Object> List<R> jobArtifacts(Function<GitLabCiJobArtifactSelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobs(
            Paging paging, GitLabPipelineJobsFilter filter, Function<GitLabCiJobSelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobs(Paging paging, Function<GitLabCiJobSelector, R> selection);

    boolean latest();

    <R extends @Nullable Object> Connection<R> manualVariables(
            Paging paging, Function<GitLabPipelineManualVariableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);

    @Nullable GitLabPipelineMergeRequestEventType mergeRequestEventType();

    @Nullable String name();

    @Nullable String path();

    <R extends @Nullable Object> @Nullable R pipelineSchedule(Function<GitLabPipelineScheduleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Double queuedDuration();

    @Nullable String ref();

    @Nullable String refPath();

    String refText();

    boolean retryable();

    <R extends @Nullable Object> @Nullable R securityReportFinding(
            String uuid, Function<GitLabPipelineSecurityReportFindingSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityReportFindings(
            Paging paging,
            GitLabPipelineSecurityReportFindingsFilter filter,
            Function<GitLabPipelineSecurityReportFindingSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityReportFindings(
            Paging paging, Function<GitLabPipelineSecurityReportFindingSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityReportSummary(
            Function<GitLabSecurityReportSummarySelector, R> selection);

    @Nullable String sha(GitLabPipelineShaFilter filter);

    @Nullable String sha();

    @Nullable String source();

    <R extends @Nullable Object> @Nullable R sourceJob(Function<GitLabCiJobSelector, R> selection);

    <R extends @Nullable Object> Connection<R> stages(Paging paging, Function<GitLabCiStageSelector, R> selection);

    @Nullable Instant startedAt();

    GitLabPipelineStatusEnum status();

    boolean stuck();

    <R extends @Nullable Object> R testReportSummary(Function<GitLabTestReportSummarySelector, R> selection);

    <R extends @Nullable Object> @Nullable R testSuite(
            List<String> buildIds, Function<GitLabTestSuiteSelector, R> selection);

    int totalJobs();

    boolean trigger();

    @Nullable String triggeredByPath();

    boolean troubleshootJobWithAi();

    String type();

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R upstream(Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(Function<GitLabPipelinePermissionsSelector, R> selection);

    @Nullable Boolean usesNeeds();

    <R extends @Nullable Object> Connection<R> warningMessages(
            Paging paging, Function<GitLabPipelineMessageSelector, R> selection);

    boolean warnings();

    @Nullable String yamlErrorMessages();

    boolean yamlErrors();
}
