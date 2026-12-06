package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiGovernanceMetricsTopUsersFilterBuilder {

    private Integer limit;

    private GitLabAiGovernanceMetricsTopUsersFilterBuilder() {}

    public static GitLabAiGovernanceMetricsTopUsersFilterBuilder builder() {
        return new GitLabAiGovernanceMetricsTopUsersFilterBuilder();
    }

    public static GitLabAiGovernanceMetricsTopUsersFilterBuilder builder(final GitLabAiGovernanceMetricsTopUsersFilter from) {
        return new GitLabAiGovernanceMetricsTopUsersFilterBuilder()
                .limit(from.limit());
    }

    public GitLabAiGovernanceMetricsTopUsersFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabAiGovernanceMetricsTopUsersFilter build() {
        return new GitLabAiGovernanceMetricsTopUsersFilter(limit);
    }
}
