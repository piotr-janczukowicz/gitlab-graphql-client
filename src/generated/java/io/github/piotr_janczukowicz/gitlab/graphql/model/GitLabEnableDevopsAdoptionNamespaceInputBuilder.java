package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEnableDevopsAdoptionNamespaceInputBuilder {

    private String clientMutationId;
    private String namespaceId;
    private String displayNamespaceId;

    private GitLabEnableDevopsAdoptionNamespaceInputBuilder() {}

    public static GitLabEnableDevopsAdoptionNamespaceInputBuilder builder() {
        return new GitLabEnableDevopsAdoptionNamespaceInputBuilder();
    }

    public static GitLabEnableDevopsAdoptionNamespaceInputBuilder builder(final GitLabEnableDevopsAdoptionNamespaceInput from) {
        return new GitLabEnableDevopsAdoptionNamespaceInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceId(from.namespaceId())
                .displayNamespaceId(from.displayNamespaceId());
    }

    public GitLabEnableDevopsAdoptionNamespaceInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEnableDevopsAdoptionNamespaceInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabEnableDevopsAdoptionNamespaceInputBuilder displayNamespaceId(final String displayNamespaceId) {
        this.displayNamespaceId = displayNamespaceId;
        return this;
    }

    public GitLabEnableDevopsAdoptionNamespaceInput build() {
        return new GitLabEnableDevopsAdoptionNamespaceInput(clientMutationId, namespaceId, displayNamespaceId);
    }
}
