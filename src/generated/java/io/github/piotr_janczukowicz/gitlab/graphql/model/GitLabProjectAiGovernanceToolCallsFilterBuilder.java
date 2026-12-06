package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAiGovernanceToolCallsFilterBuilder {

    private GitLabAiGovernanceMetricsTimeframe timeframe;
    private GitLabAiGovernanceAgentClass agentClass;

    private GitLabProjectAiGovernanceToolCallsFilterBuilder() {}

    public static GitLabProjectAiGovernanceToolCallsFilterBuilder builder() {
        return new GitLabProjectAiGovernanceToolCallsFilterBuilder();
    }

    public static GitLabProjectAiGovernanceToolCallsFilterBuilder builder(final GitLabProjectAiGovernanceToolCallsFilter from) {
        return new GitLabProjectAiGovernanceToolCallsFilterBuilder()
                .timeframe(from.timeframe())
                .agentClass(from.agentClass());
    }

    public GitLabProjectAiGovernanceToolCallsFilterBuilder timeframe(final GitLabAiGovernanceMetricsTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabProjectAiGovernanceToolCallsFilterBuilder agentClass(final GitLabAiGovernanceAgentClass agentClass) {
        this.agentClass = agentClass;
        return this;
    }

    public GitLabProjectAiGovernanceToolCallsFilter build() {
        return new GitLabProjectAiGovernanceToolCallsFilter(timeframe, agentClass);
    }
}
