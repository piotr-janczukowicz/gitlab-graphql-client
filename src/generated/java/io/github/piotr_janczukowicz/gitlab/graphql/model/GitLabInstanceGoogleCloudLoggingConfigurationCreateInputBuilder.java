package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String googleProjectIdName;
    private String clientEmail;
    private String logIdName;
    private String privateKey;

    private GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder() {}

    public static GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder builder() {
        return new GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder();
    }

    public static GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder builder(final GitLabInstanceGoogleCloudLoggingConfigurationCreateInput from) {
        return new GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .googleProjectIdName(from.googleProjectIdName())
                .clientEmail(from.clientEmail())
                .logIdName(from.logIdName())
                .privateKey(from.privateKey());
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder googleProjectIdName(final String googleProjectIdName) {
        this.googleProjectIdName = googleProjectIdName;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder clientEmail(final String clientEmail) {
        this.clientEmail = clientEmail;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder logIdName(final String logIdName) {
        this.logIdName = logIdName;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder privateKey(final String privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationCreateInput build() {
        return new GitLabInstanceGoogleCloudLoggingConfigurationCreateInput(clientMutationId, name, googleProjectIdName, clientEmail, logIdName, privateKey);
    }
}
