package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder() {}

    public static GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder builder() {
        return new GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder();
    }

    public static GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder builder(final GitLabAuditEventsAmazonS3ConfigurationDeleteInput from) {
        return new GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationDeleteInput build() {
        return new GitLabAuditEventsAmazonS3ConfigurationDeleteInput(clientMutationId, id);
    }
}
