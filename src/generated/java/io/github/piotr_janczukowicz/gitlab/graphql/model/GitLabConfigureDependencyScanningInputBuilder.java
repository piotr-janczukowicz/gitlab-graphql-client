package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabConfigureDependencyScanningInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabConfigureDependencyScanningInputBuilder() {}

    public static GitLabConfigureDependencyScanningInputBuilder builder() {
        return new GitLabConfigureDependencyScanningInputBuilder();
    }

    public static GitLabConfigureDependencyScanningInputBuilder builder(final GitLabConfigureDependencyScanningInput from) {
        return new GitLabConfigureDependencyScanningInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabConfigureDependencyScanningInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabConfigureDependencyScanningInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabConfigureDependencyScanningInput build() {
        return new GitLabConfigureDependencyScanningInput(clientMutationId, projectPath);
    }
}
