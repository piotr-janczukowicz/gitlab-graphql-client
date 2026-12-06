package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiGovernanceMetricsTopProjectsFilterBuilder {

    private Integer limit;

    private GitLabAiGovernanceMetricsTopProjectsFilterBuilder() {}

    public static GitLabAiGovernanceMetricsTopProjectsFilterBuilder builder() {
        return new GitLabAiGovernanceMetricsTopProjectsFilterBuilder();
    }

    public static GitLabAiGovernanceMetricsTopProjectsFilterBuilder builder(final GitLabAiGovernanceMetricsTopProjectsFilter from) {
        return new GitLabAiGovernanceMetricsTopProjectsFilterBuilder()
                .limit(from.limit());
    }

    public GitLabAiGovernanceMetricsTopProjectsFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabAiGovernanceMetricsTopProjectsFilter build() {
        return new GitLabAiGovernanceMetricsTopProjectsFilter(limit);
    }
}
