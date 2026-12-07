package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSendToSoftwareFactoryInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemSendToSoftwareFactoryInputBuilder() {}

    public static GitLabWorkItemSendToSoftwareFactoryInputBuilder builder() {
        return new GitLabWorkItemSendToSoftwareFactoryInputBuilder();
    }

    public static GitLabWorkItemSendToSoftwareFactoryInputBuilder builder(final GitLabWorkItemSendToSoftwareFactoryInput from) {
        return new GitLabWorkItemSendToSoftwareFactoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemSendToSoftwareFactoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSendToSoftwareFactoryInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemSendToSoftwareFactoryInput build() {
        return new GitLabWorkItemSendToSoftwareFactoryInput(clientMutationId, id);
    }
}
