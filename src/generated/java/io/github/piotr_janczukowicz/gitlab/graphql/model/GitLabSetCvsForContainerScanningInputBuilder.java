package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetCvsForContainerScanningInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private Boolean enable;

    private GitLabSetCvsForContainerScanningInputBuilder() {}

    public static GitLabSetCvsForContainerScanningInputBuilder builder() {
        return new GitLabSetCvsForContainerScanningInputBuilder();
    }

    public static GitLabSetCvsForContainerScanningInputBuilder builder(final GitLabSetCvsForContainerScanningInput from) {
        return new GitLabSetCvsForContainerScanningInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .enable(from.enable());
    }

    public GitLabSetCvsForContainerScanningInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetCvsForContainerScanningInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSetCvsForContainerScanningInputBuilder enable(final Boolean enable) {
        this.enable = enable;
        return this;
    }

    public GitLabSetCvsForContainerScanningInput build() {
        return new GitLabSetCvsForContainerScanningInput(clientMutationId, projectPath, enable);
    }
}
