package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceExternalAuditEventDestinationCreateInputBuilder {

    private String clientMutationId;
    private String destinationUrl;
    private String name;

    private GitLabInstanceExternalAuditEventDestinationCreateInputBuilder() {}

    public static GitLabInstanceExternalAuditEventDestinationCreateInputBuilder builder() {
        return new GitLabInstanceExternalAuditEventDestinationCreateInputBuilder();
    }

    public static GitLabInstanceExternalAuditEventDestinationCreateInputBuilder builder(final GitLabInstanceExternalAuditEventDestinationCreateInput from) {
        return new GitLabInstanceExternalAuditEventDestinationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationUrl(from.destinationUrl())
                .name(from.name());
    }

    public GitLabInstanceExternalAuditEventDestinationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationCreateInputBuilder destinationUrl(final String destinationUrl) {
        this.destinationUrl = destinationUrl;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationCreateInput build() {
        return new GitLabInstanceExternalAuditEventDestinationCreateInput(clientMutationId, destinationUrl, name);
    }
}
