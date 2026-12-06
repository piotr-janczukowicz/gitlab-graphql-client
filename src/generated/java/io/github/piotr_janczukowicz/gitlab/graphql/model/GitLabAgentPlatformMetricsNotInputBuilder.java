package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAgentPlatformMetricsNotInputBuilder {

    private List<String> flowTypes;

    private GitLabAgentPlatformMetricsNotInputBuilder() {}

    public static GitLabAgentPlatformMetricsNotInputBuilder builder() {
        return new GitLabAgentPlatformMetricsNotInputBuilder();
    }

    public static GitLabAgentPlatformMetricsNotInputBuilder builder(final GitLabAgentPlatformMetricsNotInput from) {
        return new GitLabAgentPlatformMetricsNotInputBuilder()
                .flowTypes(from.flowTypes());
    }

    public GitLabAgentPlatformMetricsNotInputBuilder flowTypes(final List<String> flowTypes) {
        this.flowTypes = flowTypes;
        return this;
    }

    public GitLabAgentPlatformMetricsNotInput build() {
        return new GitLabAgentPlatformMetricsNotInput(flowTypes);
    }
}
