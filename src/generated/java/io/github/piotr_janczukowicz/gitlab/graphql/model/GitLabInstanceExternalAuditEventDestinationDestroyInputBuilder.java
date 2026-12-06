package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder() {}

    public static GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder builder() {
        return new GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder();
    }

    public static GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder builder(final GitLabInstanceExternalAuditEventDestinationDestroyInput from) {
        return new GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationDestroyInput build() {
        return new GitLabInstanceExternalAuditEventDestinationDestroyInput(clientMutationId, id);
    }
}
