package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAiGovernanceToolCallsFilterBuilder {

    private GitLabAiGovernanceMetricsTimeframe timeframe;
    private GitLabAiGovernanceAgentClass agentClass;

    private GitLabGroupAiGovernanceToolCallsFilterBuilder() {}

    public static GitLabGroupAiGovernanceToolCallsFilterBuilder builder() {
        return new GitLabGroupAiGovernanceToolCallsFilterBuilder();
    }

    public static GitLabGroupAiGovernanceToolCallsFilterBuilder builder(final GitLabGroupAiGovernanceToolCallsFilter from) {
        return new GitLabGroupAiGovernanceToolCallsFilterBuilder()
                .timeframe(from.timeframe())
                .agentClass(from.agentClass());
    }

    public GitLabGroupAiGovernanceToolCallsFilterBuilder timeframe(final GitLabAiGovernanceMetricsTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabGroupAiGovernanceToolCallsFilterBuilder agentClass(final GitLabAiGovernanceAgentClass agentClass) {
        this.agentClass = agentClass;
        return this;
    }

    public GitLabGroupAiGovernanceToolCallsFilter build() {
        return new GitLabGroupAiGovernanceToolCallsFilter(timeframe, agentClass);
    }
}
