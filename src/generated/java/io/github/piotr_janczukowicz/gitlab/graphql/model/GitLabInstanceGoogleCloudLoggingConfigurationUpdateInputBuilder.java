package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder {

    private String clientMutationId;
    private String name;
    private String googleProjectIdName;
    private String clientEmail;
    private String logIdName;
    private String privateKey;
    private Boolean active;
    private String id;

    private GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder() {}

    public static GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder builder() {
        return new GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder();
    }

    public static GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder builder(final GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput from) {
        return new GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .googleProjectIdName(from.googleProjectIdName())
                .clientEmail(from.clientEmail())
                .logIdName(from.logIdName())
                .privateKey(from.privateKey())
                .active(from.active())
                .id(from.id());
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder googleProjectIdName(final String googleProjectIdName) {
        this.googleProjectIdName = googleProjectIdName;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder clientEmail(final String clientEmail) {
        this.clientEmail = clientEmail;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder logIdName(final String logIdName) {
        this.logIdName = logIdName;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder privateKey(final String privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput build() {
        return new GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput(clientMutationId, name, googleProjectIdName, clientEmail, logIdName, privateKey, active, id);
    }
}
