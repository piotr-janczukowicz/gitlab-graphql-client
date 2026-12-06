package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String accessKeyXid;
    private String secretAccessKey;
    private String bucketName;
    private Boolean active;
    private String awsRegion;

    private GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder() {}

    public static GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder builder() {
        return new GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder();
    }

    public static GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder builder(final GitLabAuditEventsAmazonS3ConfigurationUpdateInput from) {
        return new GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .accessKeyXid(from.accessKeyXid())
                .secretAccessKey(from.secretAccessKey())
                .bucketName(from.bucketName())
                .active(from.active())
                .awsRegion(from.awsRegion());
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder accessKeyXid(final String accessKeyXid) {
        this.accessKeyXid = accessKeyXid;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder secretAccessKey(final String secretAccessKey) {
        this.secretAccessKey = secretAccessKey;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder bucketName(final String bucketName) {
        this.bucketName = bucketName;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder awsRegion(final String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationUpdateInput build() {
        return new GitLabAuditEventsAmazonS3ConfigurationUpdateInput(clientMutationId, id, name, accessKeyXid, secretAccessKey, bucketName, active, awsRegion);
    }
}
