package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder {

    private List<String> status;

    private GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder() {}

    public static GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder builder() {
        return new GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder();
    }

    public static GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder builder(final GitLabDuoWorkflowsAggregationResponseTotalCountFilter from) {
        return new GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder()
                .status(from.status());
    }

    public GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder status(final List<String> status) {
        this.status = status;
        return this;
    }

    public GitLabDuoWorkflowsAggregationResponseTotalCountFilter build() {
        return new GitLabDuoWorkflowsAggregationResponseTotalCountFilter(status);
    }
}
