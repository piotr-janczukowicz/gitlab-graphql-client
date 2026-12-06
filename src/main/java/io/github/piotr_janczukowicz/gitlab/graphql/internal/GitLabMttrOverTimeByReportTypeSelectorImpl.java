package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeByReportTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMttrOverTimeByReportTypeSelectorImpl implements GitLabMttrOverTimeByReportTypeSelector {

    private final Cursor cursor;

    GitLabMttrOverTimeByReportTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public @Nullable Double mttr() {
        return cursor.scalar("mttr", LeafType.FLOAT);
    }

    @Override
    public GitLabVulnerabilityReportType reportType() {
        return cursor.requiredScalar(
                "reportType", LeafType.ofEnum(GitLabVulnerabilityReportType::of, GitLabVulnerabilityReportType.SAST));
    }

    @Override
    public double sumDays() {
        return cursor.requiredScalar("sumDays", LeafType.FLOAT);
    }
}
