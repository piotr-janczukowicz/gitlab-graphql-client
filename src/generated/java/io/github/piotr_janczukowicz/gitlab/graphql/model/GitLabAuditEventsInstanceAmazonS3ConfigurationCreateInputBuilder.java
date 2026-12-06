package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String accessKeyXid;
    private String secretAccessKey;
    private String bucketName;
    private String awsRegion;

    private GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder() {}

    public static GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder builder() {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder();
    }

    public static GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder builder(final GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInput from) {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .accessKeyXid(from.accessKeyXid())
                .secretAccessKey(from.secretAccessKey())
                .bucketName(from.bucketName())
                .awsRegion(from.awsRegion());
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder accessKeyXid(final String accessKeyXid) {
        this.accessKeyXid = accessKeyXid;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder secretAccessKey(final String secretAccessKey) {
        this.secretAccessKey = secretAccessKey;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder bucketName(final String bucketName) {
        this.bucketName = bucketName;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder awsRegion(final String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
    }

    public GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInput build() {
        return new GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInput(clientMutationId, name, accessKeyXid, secretAccessKey, bucketName, awsRegion);
    }
}
