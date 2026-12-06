package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAiGovernanceMetricsFilterBuilder {

    private GitLabAiGovernanceMetricsTimeframe timeframe;
    private GitLabAiGovernanceAgentClass agentClass;

    private GitLabProjectAiGovernanceMetricsFilterBuilder() {}

    public static GitLabProjectAiGovernanceMetricsFilterBuilder builder() {
        return new GitLabProjectAiGovernanceMetricsFilterBuilder();
    }

    public static GitLabProjectAiGovernanceMetricsFilterBuilder builder(final GitLabProjectAiGovernanceMetricsFilter from) {
        return new GitLabProjectAiGovernanceMetricsFilterBuilder()
                .timeframe(from.timeframe())
                .agentClass(from.agentClass());
    }

    public GitLabProjectAiGovernanceMetricsFilterBuilder timeframe(final GitLabAiGovernanceMetricsTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabProjectAiGovernanceMetricsFilterBuilder agentClass(final GitLabAiGovernanceAgentClass agentClass) {
        this.agentClass = agentClass;
        return this;
    }

    public GitLabProjectAiGovernanceMetricsFilter build() {
        return new GitLabProjectAiGovernanceMetricsFilter(timeframe, agentClass);
    }
}
