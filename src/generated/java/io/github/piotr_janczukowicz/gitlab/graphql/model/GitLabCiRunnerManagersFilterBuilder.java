package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiRunnerManagersFilterBuilder {

    private String systemId;
    private GitLabCiRunnerStatus status;

    private GitLabCiRunnerManagersFilterBuilder() {}

    public static GitLabCiRunnerManagersFilterBuilder builder() {
        return new GitLabCiRunnerManagersFilterBuilder();
    }

    public static GitLabCiRunnerManagersFilterBuilder builder(final GitLabCiRunnerManagersFilter from) {
        return new GitLabCiRunnerManagersFilterBuilder()
                .systemId(from.systemId())
                .status(from.status());
    }

    public GitLabCiRunnerManagersFilterBuilder systemId(final String systemId) {
        this.systemId = systemId;
        return this;
    }

    public GitLabCiRunnerManagersFilterBuilder status(final GitLabCiRunnerStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiRunnerManagersFilter build() {
        return new GitLabCiRunnerManagersFilter(systemId, status);
    }
}
