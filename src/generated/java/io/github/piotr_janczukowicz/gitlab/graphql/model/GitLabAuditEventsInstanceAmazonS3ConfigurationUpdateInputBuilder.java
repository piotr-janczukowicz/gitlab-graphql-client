package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String accessKeyXid;
    private String secretAccessKey;
    private String bucketName;
    private String awsRegion;
    private Boolean active;

    private GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder() {}

    public static GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder builder() {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder();
    }

    public static GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder builder(final GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput from) {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .accessKeyXid(from.accessKeyXid())
                .secretAccessKey(from.secretAccessKey())
                .bucketName(from.bucketName())
                .awsRegion(from.awsRegion())
                .active(from.active());
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder accessKeyXid(final String accessKeyXid) {
        this.accessKeyXid = accessKeyXid;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder secretAccessKey(final String secretAccessKey) {
        this.secretAccessKey = secretAccessKey;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder bucketName(final String bucketName) {
        this.bucketName = bucketName;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder awsRegion(final String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput build() {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput(clientMutationId, id, name, accessKeyXid, secretAccessKey, bucketName, awsRegion, active);
    }
}
