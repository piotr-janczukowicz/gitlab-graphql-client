package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder() {}

    public static GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder builder() {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder();
    }

    public static GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder builder(final GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInput from) {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInput build() {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInput(clientMutationId, id);
    }
}
