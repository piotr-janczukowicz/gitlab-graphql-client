package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabExternalAuditEventDestinationDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabExternalAuditEventDestinationDestroyInputBuilder() {}

    public static GitLabExternalAuditEventDestinationDestroyInputBuilder builder() {
        return new GitLabExternalAuditEventDestinationDestroyInputBuilder();
    }

    public static GitLabExternalAuditEventDestinationDestroyInputBuilder builder(final GitLabExternalAuditEventDestinationDestroyInput from) {
        return new GitLabExternalAuditEventDestinationDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabExternalAuditEventDestinationDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabExternalAuditEventDestinationDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabExternalAuditEventDestinationDestroyInput build() {
        return new GitLabExternalAuditEventDestinationDestroyInput(clientMutationId, id);
    }
}
