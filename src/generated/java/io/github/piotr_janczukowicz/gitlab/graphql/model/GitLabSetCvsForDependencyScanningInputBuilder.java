package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetCvsForDependencyScanningInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private Boolean enable;

    private GitLabSetCvsForDependencyScanningInputBuilder() {}

    public static GitLabSetCvsForDependencyScanningInputBuilder builder() {
        return new GitLabSetCvsForDependencyScanningInputBuilder();
    }

    public static GitLabSetCvsForDependencyScanningInputBuilder builder(final GitLabSetCvsForDependencyScanningInput from) {
        return new GitLabSetCvsForDependencyScanningInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .enable(from.enable());
    }

    public GitLabSetCvsForDependencyScanningInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetCvsForDependencyScanningInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSetCvsForDependencyScanningInputBuilder enable(final Boolean enable) {
        this.enable = enable;
        return this;
    }

    public GitLabSetCvsForDependencyScanningInput build() {
        return new GitLabSetCvsForDependencyScanningInput(clientMutationId, projectPath, enable);
    }
}
