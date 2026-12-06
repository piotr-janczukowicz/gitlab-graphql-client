package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGoogleCloudLoggingConfigurationCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String groupPath;
    private String googleProjectIdName;
    private String clientEmail;
    private String logIdName;
    private String privateKey;

    private GitLabGoogleCloudLoggingConfigurationCreateInputBuilder() {}

    public static GitLabGoogleCloudLoggingConfigurationCreateInputBuilder builder() {
        return new GitLabGoogleCloudLoggingConfigurationCreateInputBuilder();
    }

    public static GitLabGoogleCloudLoggingConfigurationCreateInputBuilder builder(final GitLabGoogleCloudLoggingConfigurationCreateInput from) {
        return new GitLabGoogleCloudLoggingConfigurationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .groupPath(from.groupPath())
                .googleProjectIdName(from.googleProjectIdName())
                .clientEmail(from.clientEmail())
                .logIdName(from.logIdName())
                .privateKey(from.privateKey());
    }

    public GitLabGoogleCloudLoggingConfigurationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationCreateInputBuilder googleProjectIdName(final String googleProjectIdName) {
        this.googleProjectIdName = googleProjectIdName;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationCreateInputBuilder clientEmail(final String clientEmail) {
        this.clientEmail = clientEmail;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationCreateInputBuilder logIdName(final String logIdName) {
        this.logIdName = logIdName;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationCreateInputBuilder privateKey(final String privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationCreateInput build() {
        return new GitLabGoogleCloudLoggingConfigurationCreateInput(clientMutationId, name, groupPath, googleProjectIdName, clientEmail, logIdName, privateKey);
    }
}
