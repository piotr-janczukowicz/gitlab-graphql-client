package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String groupPath;
    private String accessKeyXid;
    private String secretAccessKey;
    private String bucketName;
    private String awsRegion;

    private GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder() {}

    public static GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder builder() {
        return new GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder();
    }

    public static GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder builder(final GitLabAuditEventsAmazonS3ConfigurationCreateInput from) {
        return new GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .groupPath(from.groupPath())
                .accessKeyXid(from.accessKeyXid())
                .secretAccessKey(from.secretAccessKey())
                .bucketName(from.bucketName())
                .awsRegion(from.awsRegion());
    }

    public GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder accessKeyXid(final String accessKeyXid) {
        this.accessKeyXid = accessKeyXid;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder secretAccessKey(final String secretAccessKey) {
        this.secretAccessKey = secretAccessKey;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder bucketName(final String bucketName) {
        this.bucketName = bucketName;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder awsRegion(final String awsRegion) {
        this.awsRegion = awsRegion;
        return this;
    }

    public GitLabAuditEventsAmazonS3ConfigurationCreateInput build() {
        return new GitLabAuditEventsAmazonS3ConfigurationCreateInput(clientMutationId, name, groupPath, accessKeyXid, secretAccessKey, bucketName, awsRegion);
    }
}
