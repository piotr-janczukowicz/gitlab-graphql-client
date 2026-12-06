package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkCoverageSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabComplianceFrameworkCoverageSummarySelectorImpl
        implements GitLabComplianceFrameworkCoverageSummarySelector {

    private final Cursor cursor;

    GitLabComplianceFrameworkCoverageSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int coveredCount() {
        return cursor.requiredScalar("coveredCount", LeafType.INT);
    }

    @Override
    public int totalProjects() {
        return cursor.requiredScalar("totalProjects", LeafType.INT);
    }
}
