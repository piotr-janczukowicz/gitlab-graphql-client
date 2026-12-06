package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabExternalAuditEventDestinationCreateInputBuilder {

    private String clientMutationId;
    private String destinationUrl;
    private String name;
    private String groupPath;
    private String verificationToken;

    private GitLabExternalAuditEventDestinationCreateInputBuilder() {}

    public static GitLabExternalAuditEventDestinationCreateInputBuilder builder() {
        return new GitLabExternalAuditEventDestinationCreateInputBuilder();
    }

    public static GitLabExternalAuditEventDestinationCreateInputBuilder builder(final GitLabExternalAuditEventDestinationCreateInput from) {
        return new GitLabExternalAuditEventDestinationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationUrl(from.destinationUrl())
                .name(from.name())
                .groupPath(from.groupPath())
                .verificationToken(from.verificationToken());
    }

    public GitLabExternalAuditEventDestinationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabExternalAuditEventDestinationCreateInputBuilder destinationUrl(final String destinationUrl) {
        this.destinationUrl = destinationUrl;
        return this;
    }

    public GitLabExternalAuditEventDestinationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabExternalAuditEventDestinationCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabExternalAuditEventDestinationCreateInputBuilder verificationToken(final String verificationToken) {
        this.verificationToken = verificationToken;
        return this;
    }

    public GitLabExternalAuditEventDestinationCreateInput build() {
        return new GitLabExternalAuditEventDestinationCreateInput(clientMutationId, destinationUrl, name, groupPath, verificationToken);
    }
}
