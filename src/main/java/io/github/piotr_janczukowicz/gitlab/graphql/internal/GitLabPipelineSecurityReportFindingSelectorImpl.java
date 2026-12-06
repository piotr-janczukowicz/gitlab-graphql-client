package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssetTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSeverityOverrideSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDismissalReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityEvidenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityIssueLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityRemediationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityScannerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityValidityDisplayState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineSecurityReportFindingSelectorImpl implements GitLabPipelineSecurityReportFindingSelector {

    private final Cursor cursor;

    GitLabPipelineSecurityReportFindingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean aiResolutionAvailable() {
        return cursor.scalar("aiResolutionAvailable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean aiResolutionEnabled() {
        return cursor.scalar("aiResolutionEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> assets(final Function<GitLabAssetTypeSelector, R> selection) {
        return cursor.list("assets", child -> selection.apply(new GitLabAssetTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> details(
            final Function<GitLabVulnerabilityDetailSelector, R> selection) {
        return cursor.requiredList(
                "details", child -> selection.apply(new GitLabVulnerabilityDetailSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabVulnerabilityDismissalReason dismissalReason() {
        return cursor.scalar(
                "dismissalReason",
                LeafType.ofEnum(
                        GitLabVulnerabilityDismissalReason::of, GitLabVulnerabilityDismissalReason.ACCEPTABLE_RISK));
    }

    @Override
    public @Nullable Instant dismissedAt() {
        return cursor.scalar("dismissedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dismissedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("dismissedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R evidence(
            final Function<GitLabVulnerabilityEvidenceSelector, R> selection) {
        return cursor.object("evidence", child -> selection.apply(new GitLabVulnerabilityEvidenceSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean falsePositive() {
        return cursor.scalar("falsePositive", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R findingTokenStatus(
            final Function<GitLabVulnerabilityFindingTokenStatusSelector, R> selection) {
        return cursor.object(
                "findingTokenStatus",
                child -> selection.apply(new GitLabVulnerabilityFindingTokenStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> identifiers(
            final Function<GitLabVulnerabilityIdentifierSelector, R> selection) {
        return cursor.requiredList(
                "identifiers", child -> selection.apply(new GitLabVulnerabilityIdentifierSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueLinks(
            final Paging paging, final Function<GitLabVulnerabilityIssueLinkSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "issueLinks",
                child -> selection.apply(new GitLabVulnerabilityIssueLinkSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> List<R> links(final Function<GitLabVulnerabilityLinkSelector, R> selection) {
        return cursor.list("links", child -> selection.apply(new GitLabVulnerabilityLinkSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R location(
            final Function<GitLabVulnerabilityLocationSelector, R> selection) {
        return cursor.object("location", child -> selection.apply(new GitLabVulnerabilityLocationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequest(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.object("mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabVulnerabilitySeverity originalSeverity() {
        return cursor.scalar(
                "originalSeverity", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> remediations(
            final Function<GitLabVulnerabilityRemediationTypeSelector, R> selection) {
        return cursor.list(
                "remediations", child -> selection.apply(new GitLabVulnerabilityRemediationTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabVulnerabilityReportType reportType() {
        return cursor.scalar(
                "reportType", LeafType.ofEnum(GitLabVulnerabilityReportType::of, GitLabVulnerabilityReportType.SAST));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R scanner(
            final Function<GitLabVulnerabilityScannerSelector, R> selection) {
        return cursor.object("scanner", child -> selection.apply(new GitLabVulnerabilityScannerSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabVulnerabilitySeverity severity() {
        return cursor.scalar(
                "severity", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> severityOverrides(
            final Paging paging, final Function<GitLabSeverityOverrideSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "severityOverrides",
                child -> selection.apply(new GitLabSeverityOverrideSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String solution() {
        return cursor.scalar("solution", LeafType.STRING);
    }

    @Override
    public @Nullable String solutionHtml() {
        return cursor.scalar("solutionHtml", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabVulnerabilityState state() {
        return cursor.scalar(
                "state", LeafType.ofEnum(GitLabVulnerabilityState::of, GitLabVulnerabilityState.CONFIRMED));
    }

    @Override
    public @Nullable String stateComment() {
        return cursor.scalar("stateComment", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public boolean unverified() {
        return cursor.requiredScalar("unverified", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabPipelineSecurityReportFindingPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabPipelineSecurityReportFindingPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String uuid() {
        return cursor.scalar("uuid", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabVulnerabilityValidityDisplayState validityDisplayState() {
        return cursor.scalar(
                "validityDisplayState",
                LeafType.ofEnum(
                        GitLabVulnerabilityValidityDisplayState::of, GitLabVulnerabilityValidityDisplayState.ACTIVE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerability(
            final Function<GitLabVulnerabilitySelector, R> selection) {
        return cursor.object("vulnerability", child -> selection.apply(new GitLabVulnerabilitySelectorImpl(child)));
    }
}
