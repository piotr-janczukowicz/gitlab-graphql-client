package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabExternalAuditEventDestinationUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String destinationUrl;
    private String name;
    private Boolean active;

    private GitLabExternalAuditEventDestinationUpdateInputBuilder() {}

    public static GitLabExternalAuditEventDestinationUpdateInputBuilder builder() {
        return new GitLabExternalAuditEventDestinationUpdateInputBuilder();
    }

    public static GitLabExternalAuditEventDestinationUpdateInputBuilder builder(final GitLabExternalAuditEventDestinationUpdateInput from) {
        return new GitLabExternalAuditEventDestinationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .destinationUrl(from.destinationUrl())
                .name(from.name())
                .active(from.active());
    }

    public GitLabExternalAuditEventDestinationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabExternalAuditEventDestinationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabExternalAuditEventDestinationUpdateInputBuilder destinationUrl(final String destinationUrl) {
        this.destinationUrl = destinationUrl;
        return this;
    }

    public GitLabExternalAuditEventDestinationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabExternalAuditEventDestinationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabExternalAuditEventDestinationUpdateInput build() {
        return new GitLabExternalAuditEventDestinationUpdateInput(clientMutationId, id, destinationUrl, name, active);
    }
}
