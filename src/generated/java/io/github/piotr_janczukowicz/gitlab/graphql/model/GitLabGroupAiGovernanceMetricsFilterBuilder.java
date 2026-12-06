package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAiGovernanceMetricsFilterBuilder {

    private GitLabAiGovernanceMetricsTimeframe timeframe;
    private GitLabAiGovernanceAgentClass agentClass;

    private GitLabGroupAiGovernanceMetricsFilterBuilder() {}

    public static GitLabGroupAiGovernanceMetricsFilterBuilder builder() {
        return new GitLabGroupAiGovernanceMetricsFilterBuilder();
    }

    public static GitLabGroupAiGovernanceMetricsFilterBuilder builder(final GitLabGroupAiGovernanceMetricsFilter from) {
        return new GitLabGroupAiGovernanceMetricsFilterBuilder()
                .timeframe(from.timeframe())
                .agentClass(from.agentClass());
    }

    public GitLabGroupAiGovernanceMetricsFilterBuilder timeframe(final GitLabAiGovernanceMetricsTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabGroupAiGovernanceMetricsFilterBuilder agentClass(final GitLabAiGovernanceAgentClass agentClass) {
        this.agentClass = agentClass;
        return this;
    }

    public GitLabGroupAiGovernanceMetricsFilter build() {
        return new GitLabGroupAiGovernanceMetricsFilter(timeframe, agentClass);
    }
}
