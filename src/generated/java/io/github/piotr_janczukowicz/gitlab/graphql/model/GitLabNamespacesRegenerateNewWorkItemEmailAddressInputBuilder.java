package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder {

    private String clientMutationId;
    private String fullPath;

    private GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder() {}

    public static GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder builder() {
        return new GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder();
    }

    public static GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder builder(final GitLabNamespacesRegenerateNewWorkItemEmailAddressInput from) {
        return new GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath());
    }

    public GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabNamespacesRegenerateNewWorkItemEmailAddressInput build() {
        return new GitLabNamespacesRegenerateNewWorkItemEmailAddressInput(clientMutationId, fullPath);
    }
}
