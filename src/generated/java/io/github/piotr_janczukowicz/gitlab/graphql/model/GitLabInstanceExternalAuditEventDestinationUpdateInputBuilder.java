package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String destinationUrl;
    private String name;
    private Boolean active;

    private GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder() {}

    public static GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder builder() {
        return new GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder();
    }

    public static GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder builder(final GitLabInstanceExternalAuditEventDestinationUpdateInput from) {
        return new GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .destinationUrl(from.destinationUrl())
                .name(from.name())
                .active(from.active());
    }

    public GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder destinationUrl(final String destinationUrl) {
        this.destinationUrl = destinationUrl;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabInstanceExternalAuditEventDestinationUpdateInput build() {
        return new GitLabInstanceExternalAuditEventDestinationUpdateInput(clientMutationId, id, destinationUrl, name, active);
    }
}
