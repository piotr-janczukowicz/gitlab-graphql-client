package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesOverTimeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportTypeCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerabilitiesOverTimeSelectorImpl implements GitLabVulnerabilitiesOverTimeSelector {

    private final Cursor cursor;

    GitLabVulnerabilitiesOverTimeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> byReportType(
            final Function<GitLabVulnerabilityReportTypeCountSelector, R> selection) {
        return cursor.list(
                "byReportType", child -> selection.apply(new GitLabVulnerabilityReportTypeCountSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> bySeverity(
            final Function<GitLabVulnerabilitySeverityCountSelector, R> selection) {
        return cursor.list(
                "bySeverity", child -> selection.apply(new GitLabVulnerabilitySeverityCountSelectorImpl(child)));
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public LocalDate date() {
        return cursor.requiredScalar("date", LeafType.LOCAL_DATE);
    }
}
