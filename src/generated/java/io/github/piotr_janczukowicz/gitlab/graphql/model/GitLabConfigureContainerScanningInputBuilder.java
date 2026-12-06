package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabConfigureContainerScanningInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabConfigureContainerScanningInputBuilder() {}

    public static GitLabConfigureContainerScanningInputBuilder builder() {
        return new GitLabConfigureContainerScanningInputBuilder();
    }

    public static GitLabConfigureContainerScanningInputBuilder builder(final GitLabConfigureContainerScanningInput from) {
        return new GitLabConfigureContainerScanningInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabConfigureContainerScanningInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabConfigureContainerScanningInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabConfigureContainerScanningInput build() {
        return new GitLabConfigureContainerScanningInput(clientMutationId, projectPath);
    }
}
