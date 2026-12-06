package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelinesAggregationResponseTotalCountFilterBuilder {

    private List<String> source;
    private List<String> status;

    private GitLabPipelinesAggregationResponseTotalCountFilterBuilder() {}

    public static GitLabPipelinesAggregationResponseTotalCountFilterBuilder builder() {
        return new GitLabPipelinesAggregationResponseTotalCountFilterBuilder();
    }

    public static GitLabPipelinesAggregationResponseTotalCountFilterBuilder builder(final GitLabPipelinesAggregationResponseTotalCountFilter from) {
        return new GitLabPipelinesAggregationResponseTotalCountFilterBuilder()
                .source(from.source())
                .status(from.status());
    }

    public GitLabPipelinesAggregationResponseTotalCountFilterBuilder source(final List<String> source) {
        this.source = source;
        return this;
    }

    public GitLabPipelinesAggregationResponseTotalCountFilterBuilder status(final List<String> status) {
        this.status = status;
        return this;
    }

    public GitLabPipelinesAggregationResponseTotalCountFilter build() {
        return new GitLabPipelinesAggregationResponseTotalCountFilter(source, status);
    }
}
