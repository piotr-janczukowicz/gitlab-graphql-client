package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineDuoWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineJobFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineJobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineManualVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineMergeRequestEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineShaFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportSummarySectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabShaFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestSuiteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestSuiteSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"beforeSha\":\"x\"" + ","
            + "\"cancelable\":true" + "," + "\"child\":true" + "," + "\"codeQualityReportSummary\":{\"blocker\": 1}"
            + ","
            + "\"codeQualityReports\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"commit\":{\"authorEmail\": \"x\"}" + "," + "\"commitAuthorGravatar\":\"x\"" + ","
            + "\"commitAuthorName\":\"x\"" + "," + "\"commitPath\":\"x\"" + "," + "\"commitTitle\":\"x\"" + ","
            + "\"committedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"complete\":true" + "," + "\"computeMinutes\":1.5"
            + "," + "\"configSource\":\"UNKNOWN_SOURCE\"" + "," + "\"coverage\":1.5" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"dastProfile\":{\"description\": \"x\"}" + ","
            + "\"detailedStatus\":{\"deploymentDetailsPath\": \"x\"}" + ","
            + "\"downstream\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"duoWorkflowLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"duoWorkflows\":{\"nodes\": [{\"agentName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"duration\":1" + "," + "\"enabledPartialSecurityScans\":{\"apiFuzzing\": true}" + ","
            + "\"enabledSecurityScans\":{\"apiFuzzing\": true}" + ","
            + "\"errorMessages\":{\"nodes\": [{\"content\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"failedJobsCount\":1" + "," + "\"failureReason\":\"x\"" + ","
            + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"hasManualActions\":true" + ","
            + "\"hasScheduledActions\":true" + "," + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + ","
            + "\"job\":{\"active\": true}" + "," + "\"jobArtifacts\":[{\"downloadPath\": \"x\"}]" + ","
            + "\"jobs\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"latest\":true" + ","
            + "\"manualVariables\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + ","
            + "\"mergeRequestEventType\":\"MERGED_RESULT\"" + "," + "\"name\":\"x\"" + "," + "\"path\":\"x\"" + ","
            + "\"pipelineSchedule\":{\"active\": true}" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"queuedDuration\":1.5" + "," + "\"ref\":\"x\"" + "," + "\"refPath\":\"x\"" + "," + "\"refText\":\"x\""
            + "," + "\"retryable\":true" + "," + "\"securityReportFinding\":{\"aiResolutionAvailable\": true}" + ","
            + "\"securityReportFindings\":{\"nodes\": [{\"aiResolutionAvailable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"securityReportSummary\":{\"apiFuzzing\": {\"scannedResourcesCount\": 1}}" + "," + "\"sha\":\"x\""
            + "," + "\"source\":\"x\"" + "," + "\"sourceJob\":{\"active\": true}" + ","
            + "\"stages\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"status\":\"CREATED\"" + "," + "\"stuck\":true"
            + ","
            + "\"testReportSummary\":{\"testSuites\": {\"nodes\": [{\"buildIds\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + "," + "\"testSuite\":{\"errorCount\": 1}" + "," + "\"totalJobs\":1" + "," + "\"trigger\":true" + ","
            + "\"triggeredByPath\":\"x\"" + "," + "\"troubleshootJobWithAi\":true" + "," + "\"type\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"upstream\":{\"active\": true}" + ","
            + "\"user\":{\"active\": true}" + "," + "\"userPermissions\":{\"adminPipeline\": true}" + ","
            + "\"usesNeeds\":true" + ","
            + "\"warningMessages\":{\"nodes\": [{\"content\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"warnings\":true" + "," + "\"yamlErrorMessages\":\"x\"" + "," + "\"yamlErrors\":true" + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabPipelineSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.beforeSha());
        values.add(selector.cancelable());
        values.add(selector.child());
        values.add(selector.codeQualityReportSummary(GitLabCodeQualityReportSummarySelector::blocker));
        values.add(selector.codeQualityReports(Paging.first(1), GitLabCodeQualityDegradationSelector::description));
        values.add(selector.commit(GitLabCommitSelector::authorEmail));
        values.add(selector.commitAuthorGravatar());
        values.add(selector.commitAuthorName());
        values.add(selector.commitPath());
        values.add(selector.commitTitle());
        values.add(selector.committedAt());
        values.add(selector.complete());
        values.add(selector.computeMinutes());
        values.add(selector.configSource());
        values.add(selector.coverage());
        values.add(selector.createdAt());
        values.add(selector.dastProfile(GitLabDastProfileSelector::description));
        values.add(selector.detailedStatus(GitLabDetailedStatusSelector::deploymentDetailsPath));
        values.add(selector.downstream(Paging.first(1), GitLabPipelineSelector::active));
        values.add(selector.duoWorkflowLinks(
                Paging.first(1),
                GitLabPipelineDuoWorkflowLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowPipelineLinkType.SOURCE)
                        .build(),
                GitLabDuoWorkflowPipelineLinkSelector::createdAt));
        values.add(selector.duoWorkflows(Paging.first(1), GitLabDuoWorkflowSelector::agentName));
        values.add(selector.duration());
        values.add(selector.enabledPartialSecurityScans(GitLabEnabledSecurityScansSelector::apiFuzzing));
        values.add(selector.enabledSecurityScans(GitLabEnabledSecurityScansSelector::apiFuzzing));
        values.add(selector.errorMessages(Paging.first(1), GitLabPipelineMessageSelector::content));
        values.add(selector.failedJobsCount());
        values.add(selector.failureReason());
        values.add(selector.finishedAt());
        values.add(selector.hasManualActions());
        values.add(selector.hasScheduledActions());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.job(
                GitLabPipelineJobFilterBuilder.builder().id("x").name("x").build(), GitLabCiJobSelector::active));
        values.add(selector.jobArtifacts(GitLabCiJobArtifactSelector::downloadPath));
        values.add(selector.jobs(
                Paging.first(1),
                GitLabPipelineJobsFilterBuilder.builder()
                        .jobKind(GitLabCiJobKind.BUILD)
                        .retried(true)
                        .securityReportTypes(List.of(GitLabSecurityReportTypeEnum.SAST))
                        .statuses(List.of(GitLabCiJobStatus.CREATED))
                        .whenExecuted(List.of("x"))
                        .build(),
                GitLabCiJobSelector::active));
        values.add(selector.latest());
        values.add(selector.manualVariables(Paging.first(1), GitLabPipelineManualVariableSelector::id));
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.mergeRequestEventType());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.pipelineSchedule(GitLabPipelineScheduleSelector::active));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.queuedDuration());
        values.add(selector.ref());
        values.add(selector.refPath());
        values.add(selector.refText());
        values.add(selector.retryable());
        values.add(selector.securityReportFinding(
                "x", GitLabPipelineSecurityReportFindingSelector::aiResolutionAvailable));
        values.add(selector.securityReportFindings(
                Paging.first(1),
                GitLabPipelineSecurityReportFindingsFilterBuilder.builder()
                        .reportType(List.of("x"))
                        .severity(List.of("x"))
                        .scanner(List.of("x"))
                        .state(List.of(GitLabVulnerabilityState.CONFIRMED))
                        .sort(GitLabPipelineSecurityReportFindingSort.SEVERITY_DESC)
                        .build(),
                GitLabPipelineSecurityReportFindingSelector::aiResolutionAvailable));
        values.add(selector.securityReportSummary(
                child -> child.apiFuzzing(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount)));
        values.add(selector.sha(GitLabPipelineShaFilterBuilder.builder()
                .format(GitLabShaFormat.SHORT)
                .build()));
        values.add(selector.source());
        values.add(selector.sourceJob(GitLabCiJobSelector::active));
        values.add(selector.stages(Paging.first(1), GitLabCiStageSelector::id));
        values.add(selector.startedAt());
        values.add(selector.status());
        values.add(selector.stuck());
        values.add(selector.testReportSummary(
                child -> child.testSuites(Paging.first(1), GitLabTestSuiteSummarySelector::buildIds)));
        values.add(selector.testSuite(List.of("x"), GitLabTestSuiteSelector::errorCount));
        values.add(selector.totalJobs());
        values.add(selector.trigger());
        values.add(selector.triggeredByPath());
        values.add(selector.troubleshootJobWithAi());
        values.add(selector.type());
        values.add(selector.updatedAt());
        values.add(selector.upstream(GitLabPipelineSelector::active));
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabPipelinePermissionsSelector::adminPipeline));
        values.add(selector.usesNeeds());
        values.add(selector.warningMessages(Paging.first(1), GitLabPipelineMessageSelector::content));
        values.add(selector.warnings());
        values.add(selector.yamlErrorMessages());
        values.add(selector.yamlErrors());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabPipelineSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.duoWorkflowLinks(Paging.first(1), GitLabDuoWorkflowPipelineLinkSelector::createdAt));
        values.add(selector.job(GitLabCiJobSelector::active));
        values.add(selector.jobs(Paging.first(1), GitLabCiJobSelector::active));
        values.add(selector.securityReportFindings(
                Paging.first(1), GitLabPipelineSecurityReportFindingSelector::aiResolutionAvailable));
        values.add(selector.sha());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPipelineSelectorImpl::new, GitLabPipelineSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        true,
                        true,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1.5,
                        GitLabPipelineConfigSourceEnum.UNKNOWN_SOURCE,
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        "x",
                        "x",
                        true,
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        GitLabPipelineMergeRequestEventType.MERGED_RESULT,
                        "x",
                        "x",
                        true,
                        1.5,
                        1.5,
                        "x",
                        "x",
                        "x",
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        1,
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabPipelineStatusEnum.CREATED,
                        true,
                        new Connection<>(List.of(List.of("x")), false, null),
                        1,
                        1,
                        true,
                        "x",
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        "x",
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabPipelineSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPipelineSelectorImpl::new, GitLabPipelineSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x");
    }
}
