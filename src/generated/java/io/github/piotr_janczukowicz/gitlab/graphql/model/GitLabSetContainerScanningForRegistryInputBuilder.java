package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetContainerScanningForRegistryInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private Boolean enable;

    private GitLabSetContainerScanningForRegistryInputBuilder() {}

    public static GitLabSetContainerScanningForRegistryInputBuilder builder() {
        return new GitLabSetContainerScanningForRegistryInputBuilder();
    }

    public static GitLabSetContainerScanningForRegistryInputBuilder builder(final GitLabSetContainerScanningForRegistryInput from) {
        return new GitLabSetContainerScanningForRegistryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .enable(from.enable());
    }

    public GitLabSetContainerScanningForRegistryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetContainerScanningForRegistryInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSetContainerScanningForRegistryInputBuilder enable(final Boolean enable) {
        this.enable = enable;
        return this;
    }

    public GitLabSetContainerScanningForRegistryInput build() {
        return new GitLabSetContainerScanningForRegistryInput(clientMutationId, namespacePath, enable);
    }
}
