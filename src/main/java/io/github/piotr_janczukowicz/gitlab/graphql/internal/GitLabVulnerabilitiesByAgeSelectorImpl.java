package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesByAgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportTypeCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerabilitiesByAgeSelectorImpl implements GitLabVulnerabilitiesByAgeSelector {

    private final Cursor cursor;

    GitLabVulnerabilitiesByAgeSelectorImpl(final Cursor cursor) {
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
    public @Nullable Integer count() {
        return cursor.scalar("count", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
