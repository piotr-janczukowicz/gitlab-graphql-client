package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeQualityDegradationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeQualityReportSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnabledSecurityScansSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineConfigSourceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineDuoWorkflowLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineDuoWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineJobFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineJobFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineJobsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineJobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineManualVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineMergeRequestEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineShaFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineShaFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabShaFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestSuiteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineSelectorImpl implements GitLabPipelineSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabPipelineSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String beforeSha() {
        return cursor.scalar("beforeSha", LeafType.STRING);
    }

    @Override
    public boolean cancelable() {
        return cursor.requiredScalar("cancelable", LeafType.BOOLEAN);
    }

    @Override
    public boolean child() {
        return cursor.requiredScalar("child", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeQualityReportSummary(
            final Function<GitLabCodeQualityReportSummarySelector, R> selection) {
        return cursor.object(
                "codeQualityReportSummary",
                child -> selection.apply(new GitLabCodeQualityReportSummarySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> codeQualityReports(
            final Paging paging, final Function<GitLabCodeQualityDegradationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "codeQualityReports",
                child -> selection.apply(new GitLabCodeQualityDegradationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitLabCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitLabCommitSelectorImpl(child)));
    }

    @Override
    public @Nullable String commitAuthorGravatar() {
        return cursor.scalar("commitAuthorGravatar", LeafType.STRING);
    }

    @Override
    public @Nullable String commitAuthorName() {
        return cursor.scalar("commitAuthorName", LeafType.STRING);
    }

    @Override
    public @Nullable String commitPath() {
        return cursor.scalar("commitPath", LeafType.STRING);
    }

    @Override
    public @Nullable String commitTitle() {
        return cursor.scalar("commitTitle", LeafType.STRING);
    }

    @Override
    public @Nullable Instant committedAt() {
        return cursor.scalar("committedAt", LeafType.INSTANT);
    }

    @Override
    public boolean complete() {
        return cursor.requiredScalar("complete", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Double computeMinutes() {
        return cursor.scalar("computeMinutes", LeafType.FLOAT);
    }

    @Override
    public @Nullable GitLabPipelineConfigSourceEnum configSource() {
        return cursor.scalar(
                "configSource",
                LeafType.ofEnum(GitLabPipelineConfigSourceEnum::of, GitLabPipelineConfigSourceEnum.UNKNOWN_SOURCE));
    }

    @Override
    public @Nullable Double coverage() {
        return cursor.scalar("coverage", LeafType.FLOAT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dastProfile(
            final Function<GitLabDastProfileSelector, R> selection) {
        return cursor.object("dastProfile", child -> selection.apply(new GitLabDastProfileSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R detailedStatus(final Function<GitLabDetailedStatusSelector, R> selection) {
        return cursor.requiredObject(
                "detailedStatus", child -> selection.apply(new GitLabDetailedStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> downstream(
            final Paging paging, final Function<GitLabPipelineSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "downstream",
                child -> selection.apply(new GitLabPipelineSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            final Paging paging,
            final GitLabPipelineDuoWorkflowLinksFilter filter,
            final Function<GitLabDuoWorkflowPipelineLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "duoWorkflowLinks",
                child -> selection.apply(new GitLabDuoWorkflowPipelineLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "linkType",
                        "DuoWorkflowPipelineLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowPipelineLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            final Paging paging, final Function<GitLabDuoWorkflowPipelineLinkSelector, R> selection) {
        return duoWorkflowLinks(
                paging, GitLabPipelineDuoWorkflowLinksFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflows(
            final Paging paging, final Function<GitLabDuoWorkflowSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "duoWorkflows",
                child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Integer duration() {
        return cursor.scalar("duration", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R enabledPartialSecurityScans(
            final Function<GitLabEnabledSecurityScansSelector, R> selection) {
        return cursor.requiredObject(
                "enabledPartialSecurityScans",
                child -> selection.apply(new GitLabEnabledSecurityScansSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R enabledSecurityScans(
            final Function<GitLabEnabledSecurityScansSelector, R> selection) {
        return cursor.requiredObject(
                "enabledSecurityScans", child -> selection.apply(new GitLabEnabledSecurityScansSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> errorMessages(
            final Paging paging, final Function<GitLabPipelineMessageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "errorMessages",
                child -> selection.apply(new GitLabPipelineMessageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int failedJobsCount() {
        return cursor.requiredScalar("failedJobsCount", LeafType.INT);
    }

    @Override
    public @Nullable String failureReason() {
        return cursor.scalar("failureReason", LeafType.STRING);
    }

    @Override
    public @Nullable Instant finishedAt() {
        return cursor.scalar("finishedAt", LeafType.INSTANT);
    }

    @Override
    public boolean hasManualActions() {
        return cursor.requiredScalar("hasManualActions", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasScheduledActions() {
        return cursor.requiredScalar("hasScheduledActions", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R job(
            final GitLabPipelineJobFilter filter, final Function<GitLabCiJobSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "job",
                child -> selection.apply(new GitLabCiJobSelectorImpl(child)),
                Argument.of("id", "JobID", filter.id()),
                Argument.of("name", TYPE_STRING, filter.name()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R job(final Function<GitLabCiJobSelector, R> selection) {
        return job(GitLabPipelineJobFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> jobArtifacts(final Function<GitLabCiJobArtifactSelector, R> selection) {
        return cursor.list("jobArtifacts", child -> selection.apply(new GitLabCiJobArtifactSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobs(
            final Paging paging,
            final GitLabPipelineJobsFilter filter,
            final Function<GitLabCiJobSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "jobs",
                child -> selection.apply(new GitLabCiJobSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("jobKind", "CiJobKind", filter.jobKind(), GitLabCiJobKind::value),
                Argument.of("retried", "Boolean", filter.retried()),
                Argument.of(
                        "securityReportTypes",
                        "[SecurityReportTypeEnum!]",
                        filter.securityReportTypes(),
                        GitLabSecurityReportTypeEnum::value),
                Argument.of("statuses", "[CiJobStatus!]", filter.statuses(), GitLabCiJobStatus::value),
                Argument.of("whenExecuted", TYPE_STRING_NON_NULL_LIST, filter.whenExecuted()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobs(
            final Paging paging, final Function<GitLabCiJobSelector, R> selection) {
        return jobs(paging, GitLabPipelineJobsFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean latest() {
        return cursor.requiredScalar("latest", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> manualVariables(
            final Paging paging, final Function<GitLabPipelineManualVariableSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "manualVariables",
                child -> selection.apply(new GitLabPipelineManualVariableSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequest(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.object("mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabPipelineMergeRequestEventType mergeRequestEventType() {
        return cursor.scalar(
                "mergeRequestEventType",
                LeafType.ofEnum(
                        GitLabPipelineMergeRequestEventType::of, GitLabPipelineMergeRequestEventType.MERGED_RESULT));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipelineSchedule(
            final Function<GitLabPipelineScheduleSelector, R> selection) {
        return cursor.object(
                "pipelineSchedule", child -> selection.apply(new GitLabPipelineScheduleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Double queuedDuration() {
        return cursor.scalar("queuedDuration", LeafType.FLOAT);
    }

    @Override
    public @Nullable String ref() {
        return cursor.scalar("ref", LeafType.STRING);
    }

    @Override
    public @Nullable String refPath() {
        return cursor.scalar("refPath", LeafType.STRING);
    }

    @Override
    public String refText() {
        return cursor.requiredScalar("refText", LeafType.STRING);
    }

    @Override
    public boolean retryable() {
        return cursor.requiredScalar("retryable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityReportFinding(
            final String uuid, final Function<GitLabPipelineSecurityReportFindingSelector, R> selection) {
        requireNonNull(uuid, "uuid");
        return cursor.object(
                "securityReportFinding",
                child -> selection.apply(new GitLabPipelineSecurityReportFindingSelectorImpl(child)),
                Argument.of("uuid", "String!", uuid));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityReportFindings(
            final Paging paging,
            final GitLabPipelineSecurityReportFindingsFilter filter,
            final Function<GitLabPipelineSecurityReportFindingSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "securityReportFindings",
                child -> selection.apply(new GitLabPipelineSecurityReportFindingSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("reportType", TYPE_STRING_NON_NULL_LIST, filter.reportType()),
                Argument.of("severity", TYPE_STRING_NON_NULL_LIST, filter.severity()),
                Argument.of("scanner", TYPE_STRING_NON_NULL_LIST, filter.scanner()),
                Argument.of("state", "[VulnerabilityState!]", filter.state(), GitLabVulnerabilityState::value),
                Argument.of(
                        "sort",
                        "PipelineSecurityReportFindingSort",
                        filter.sort(),
                        GitLabPipelineSecurityReportFindingSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityReportFindings(
            final Paging paging, final Function<GitLabPipelineSecurityReportFindingSelector, R> selection) {
        return securityReportFindings(
                paging,
                GitLabPipelineSecurityReportFindingsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityReportSummary(
            final Function<GitLabSecurityReportSummarySelector, R> selection) {
        return cursor.object(
                "securityReportSummary", child -> selection.apply(new GitLabSecurityReportSummarySelectorImpl(child)));
    }

    @Override
    public @Nullable String sha(final GitLabPipelineShaFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "sha", LeafType.STRING, Argument.of("format", "ShaFormat", filter.format(), GitLabShaFormat::value));
    }

    @Override
    public @Nullable String sha() {
        return sha(GitLabPipelineShaFilterBuilder.builder().build());
    }

    @Override
    public @Nullable String source() {
        return cursor.scalar("source", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sourceJob(final Function<GitLabCiJobSelector, R> selection) {
        return cursor.object("sourceJob", child -> selection.apply(new GitLabCiJobSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stages(
            final Paging paging, final Function<GitLabCiStageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "stages",
                child -> selection.apply(new GitLabCiStageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabPipelineStatusEnum status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabPipelineStatusEnum::of, GitLabPipelineStatusEnum.CREATED));
    }

    @Override
    public boolean stuck() {
        return cursor.requiredScalar("stuck", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R testReportSummary(
            final Function<GitLabTestReportSummarySelector, R> selection) {
        return cursor.requiredObject(
                "testReportSummary", child -> selection.apply(new GitLabTestReportSummarySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R testSuite(
            final List<String> buildIds, final Function<GitLabTestSuiteSelector, R> selection) {
        requireNonNull(buildIds, "buildIds");
        return cursor.object(
                "testSuite",
                child -> selection.apply(new GitLabTestSuiteSelectorImpl(child)),
                Argument.of("buildIds", "[ID!]!", buildIds));
    }

    @Override
    public int totalJobs() {
        return cursor.requiredScalar("totalJobs", LeafType.INT);
    }

    @Override
    public boolean trigger() {
        return cursor.requiredScalar("trigger", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String triggeredByPath() {
        return cursor.scalar("triggeredByPath", LeafType.STRING);
    }

    @Override
    public boolean troubleshootJobWithAi() {
        return cursor.requiredScalar("troubleshootJobWithAi", LeafType.BOOLEAN);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R upstream(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("upstream", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabPipelinePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabPipelinePermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean usesNeeds() {
        return cursor.scalar("usesNeeds", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> warningMessages(
            final Paging paging, final Function<GitLabPipelineMessageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "warningMessages",
                child -> selection.apply(new GitLabPipelineMessageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean warnings() {
        return cursor.requiredScalar("warnings", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String yamlErrorMessages() {
        return cursor.scalar("yamlErrorMessages", LeafType.STRING);
    }

    @Override
    public boolean yamlErrors() {
        return cursor.requiredScalar("yamlErrors", LeafType.BOOLEAN);
    }
}
