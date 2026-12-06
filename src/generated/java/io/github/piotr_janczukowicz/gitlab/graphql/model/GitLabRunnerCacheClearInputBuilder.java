package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRunnerCacheClearInputBuilder {

    private String clientMutationId;
    private String projectId;

    private GitLabRunnerCacheClearInputBuilder() {}

    public static GitLabRunnerCacheClearInputBuilder builder() {
        return new GitLabRunnerCacheClearInputBuilder();
    }

    public static GitLabRunnerCacheClearInputBuilder builder(final GitLabRunnerCacheClearInput from) {
        return new GitLabRunnerCacheClearInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId());
    }

    public GitLabRunnerCacheClearInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnerCacheClearInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabRunnerCacheClearInput build() {
        return new GitLabRunnerCacheClearInput(clientMutationId, projectId);
    }
}
