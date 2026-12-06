package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabValueStreamStageMetricsItemsFilterBuilder {

    private GitLabValueStreamStageItemSort sort;

    private GitLabValueStreamStageMetricsItemsFilterBuilder() {}

    public static GitLabValueStreamStageMetricsItemsFilterBuilder builder() {
        return new GitLabValueStreamStageMetricsItemsFilterBuilder();
    }

    public static GitLabValueStreamStageMetricsItemsFilterBuilder builder(final GitLabValueStreamStageMetricsItemsFilter from) {
        return new GitLabValueStreamStageMetricsItemsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabValueStreamStageMetricsItemsFilterBuilder sort(final GitLabValueStreamStageItemSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabValueStreamStageMetricsItemsFilter build() {
        return new GitLabValueStreamStageMetricsItemsFilter(sort);
    }
}
