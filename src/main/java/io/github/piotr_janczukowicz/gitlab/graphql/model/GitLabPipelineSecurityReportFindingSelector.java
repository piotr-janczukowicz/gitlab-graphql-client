package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPipelineSecurityReportFindingSelector {

    @Nullable Boolean aiResolutionAvailable();

    @Nullable Boolean aiResolutionEnabled();

    <R extends @Nullable Object> List<R> assets(Function<GitLabAssetTypeSelector, R> selection);

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> List<R> details(Function<GitLabVulnerabilityDetailSelector, R> selection);

    @Nullable GitLabVulnerabilityDismissalReason dismissalReason();

    @Nullable Instant dismissedAt();

    <R extends @Nullable Object> @Nullable R dismissedBy(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R evidence(Function<GitLabVulnerabilityEvidenceSelector, R> selection);

    @Nullable Boolean falsePositive();

    <R extends @Nullable Object> @Nullable R findingTokenStatus(
            Function<GitLabVulnerabilityFindingTokenStatusSelector, R> selection);

    <R extends @Nullable Object> List<R> identifiers(Function<GitLabVulnerabilityIdentifierSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueLinks(
            Paging paging, Function<GitLabVulnerabilityIssueLinkSelector, R> selection);

    <R extends @Nullable Object> List<R> links(Function<GitLabVulnerabilityLinkSelector, R> selection);

    <R extends @Nullable Object> @Nullable R location(Function<GitLabVulnerabilityLocationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);

    @Nullable GitLabVulnerabilitySeverity originalSeverity();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> List<R> remediations(
            Function<GitLabVulnerabilityRemediationTypeSelector, R> selection);

    @Nullable GitLabVulnerabilityReportType reportType();

    <R extends @Nullable Object> @Nullable R scanner(Function<GitLabVulnerabilityScannerSelector, R> selection);

    @Nullable GitLabVulnerabilitySeverity severity();

    <R extends @Nullable Object> Connection<R> severityOverrides(
            Paging paging, Function<GitLabSeverityOverrideSelector, R> selection);

    @Nullable String solution();

    @Nullable String solutionHtml();

    @Nullable GitLabVulnerabilityState state();

    @Nullable String stateComment();

    @Nullable String title();

    boolean unverified();

    <R extends @Nullable Object> R userPermissions(
            Function<GitLabPipelineSecurityReportFindingPermissionsSelector, R> selection);

    @Nullable String uuid();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabVulnerabilityValidityDisplayState validityDisplayState();

    <R extends @Nullable Object> @Nullable R vulnerability(Function<GitLabVulnerabilitySelector, R> selection);
}
