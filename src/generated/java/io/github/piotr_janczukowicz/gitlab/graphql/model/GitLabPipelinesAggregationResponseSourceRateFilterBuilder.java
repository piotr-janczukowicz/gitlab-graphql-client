package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelinesAggregationResponseSourceRateFilterBuilder {

    private List<String> source;

    private GitLabPipelinesAggregationResponseSourceRateFilterBuilder() {}

    public static GitLabPipelinesAggregationResponseSourceRateFilterBuilder builder() {
        return new GitLabPipelinesAggregationResponseSourceRateFilterBuilder();
    }

    public static GitLabPipelinesAggregationResponseSourceRateFilterBuilder builder(final GitLabPipelinesAggregationResponseSourceRateFilter from) {
        return new GitLabPipelinesAggregationResponseSourceRateFilterBuilder()
                .source(from.source());
    }

    public GitLabPipelinesAggregationResponseSourceRateFilterBuilder source(final List<String> source) {
        this.source = source;
        return this;
    }

    public GitLabPipelinesAggregationResponseSourceRateFilter build() {
        return new GitLabPipelinesAggregationResponseSourceRateFilter(source);
    }
}
