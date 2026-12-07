package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAggregationScopeInputBuilder {

    private List<String> groupFullPaths;
    private List<String> projectFullPaths;
    private List<String> workforceUnitIds;

    private GitLabAggregationScopeInputBuilder() {}

    public static GitLabAggregationScopeInputBuilder builder() {
        return new GitLabAggregationScopeInputBuilder();
    }

    public static GitLabAggregationScopeInputBuilder builder(final GitLabAggregationScopeInput from) {
        return new GitLabAggregationScopeInputBuilder()
                .groupFullPaths(from.groupFullPaths())
                .projectFullPaths(from.projectFullPaths())
                .workforceUnitIds(from.workforceUnitIds());
    }

    public GitLabAggregationScopeInputBuilder groupFullPaths(final List<String> groupFullPaths) {
        this.groupFullPaths = groupFullPaths;
        return this;
    }

    public GitLabAggregationScopeInputBuilder projectFullPaths(final List<String> projectFullPaths) {
        this.projectFullPaths = projectFullPaths;
        return this;
    }

    public GitLabAggregationScopeInputBuilder workforceUnitIds(final List<String> workforceUnitIds) {
        this.workforceUnitIds = workforceUnitIds;
        return this;
    }

    public GitLabAggregationScopeInput build() {
        return new GitLabAggregationScopeInput(groupFullPaths, projectFullPaths, workforceUnitIds);
    }
}
