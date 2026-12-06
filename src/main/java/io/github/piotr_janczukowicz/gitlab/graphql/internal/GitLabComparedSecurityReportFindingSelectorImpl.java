package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportFindingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportScannerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComparedSecurityReportFindingSelectorImpl implements GitLabComparedSecurityReportFindingSelector {

    private final Cursor cursor;

    GitLabComparedSecurityReportFindingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean aiResolutionEnabled() {
        return cursor.scalar("aiResolutionEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabVulnerabilitySeverity autoSeverityOverride() {
        return cursor.scalar(
                "autoSeverityOverride",
                LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> details(
            final Function<GitLabVulnerabilityDetailSelector, R> selection) {
        return cursor.requiredList(
                "details", child -> selection.apply(new GitLabVulnerabilityDetailSelectorImpl(child)));
    }

    @Override
    public @Nullable String foundByPipelineIid() {
        return cursor.scalar("foundByPipelineIid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> identifiers(
            final Function<GitLabVulnerabilityIdentifierSelector, R> selection) {
        return cursor.list(
                "identifiers", child -> selection.apply(new GitLabVulnerabilityIdentifierSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R location(
            final Function<GitLabVulnerabilityLocationSelector, R> selection) {
        return cursor.object("location", child -> selection.apply(new GitLabVulnerabilityLocationSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean matchesAutoDismissPolicy() {
        return cursor.scalar("matchesAutoDismissPolicy", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R scanner(
            final Function<GitLabComparedSecurityReportScannerSelector, R> selection) {
        return cursor.object(
                "scanner", child -> selection.apply(new GitLabComparedSecurityReportScannerSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabVulnerabilitySeverity severity() {
        return cursor.scalar(
                "severity", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }

    @Override
    public @Nullable GitLabVulnerabilityState state() {
        return cursor.scalar(
                "state", LeafType.ofEnum(GitLabVulnerabilityState::of, GitLabVulnerabilityState.CONFIRMED));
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
    public @Nullable String uuid() {
        return cursor.scalar("uuid", LeafType.STRING);
    }
}
