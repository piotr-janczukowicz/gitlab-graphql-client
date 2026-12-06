package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder {

    private Integer limit;

    private GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder() {}

    public static GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder builder() {
        return new GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder();
    }

    public static GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder builder(final GitLabAiGovernanceMetricsConnectedAgentsFilter from) {
        return new GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder()
                .limit(from.limit());
    }

    public GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabAiGovernanceMetricsConnectedAgentsFilter build() {
        return new GitLabAiGovernanceMetricsConnectedAgentsFilter(limit);
    }
}
