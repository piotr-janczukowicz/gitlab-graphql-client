package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScanFindingViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyScanFindingViolationSelectorImpl implements GitLabPolicyScanFindingViolationSelector {

    private final Cursor cursor;

    GitLabPolicyScanFindingViolationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson location() {
        return cursor.scalar("location", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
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
    public GitLabVulnerabilityReportType reportType() {
        return cursor.requiredScalar(
                "reportType", LeafType.ofEnum(GitLabVulnerabilityReportType::of, GitLabVulnerabilityReportType.SAST));
    }

    @Override
    public @Nullable GitLabVulnerabilitySeverity severity() {
        return cursor.scalar(
                "severity", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }
}
