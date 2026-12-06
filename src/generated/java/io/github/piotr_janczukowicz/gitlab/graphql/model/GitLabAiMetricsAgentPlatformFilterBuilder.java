package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiMetricsAgentPlatformFilterBuilder {

    private List<String> flowTypes;
    private GitLabAgentPlatformMetricsNotInput not;

    private GitLabAiMetricsAgentPlatformFilterBuilder() {}

    public static GitLabAiMetricsAgentPlatformFilterBuilder builder() {
        return new GitLabAiMetricsAgentPlatformFilterBuilder();
    }

    public static GitLabAiMetricsAgentPlatformFilterBuilder builder(final GitLabAiMetricsAgentPlatformFilter from) {
        return new GitLabAiMetricsAgentPlatformFilterBuilder()
                .flowTypes(from.flowTypes())
                .not(from.not());
    }

    public GitLabAiMetricsAgentPlatformFilterBuilder flowTypes(final List<String> flowTypes) {
        this.flowTypes = flowTypes;
        return this;
    }

    public GitLabAiMetricsAgentPlatformFilterBuilder not(final GitLabAgentPlatformMetricsNotInput not) {
        this.not = not;
        return this;
    }

    public GitLabAiMetricsAgentPlatformFilter build() {
        return new GitLabAiMetricsAgentPlatformFilter(flowTypes, not);
    }
}
