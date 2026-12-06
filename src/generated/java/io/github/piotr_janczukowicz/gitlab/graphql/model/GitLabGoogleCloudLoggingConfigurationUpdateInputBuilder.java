package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder {

    private String clientMutationId;
    private String name;
    private String googleProjectIdName;
    private String clientEmail;
    private String logIdName;
    private String privateKey;
    private Boolean active;
    private String id;

    private GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder() {}

    public static GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder builder() {
        return new GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder();
    }

    public static GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder builder(final GitLabGoogleCloudLoggingConfigurationUpdateInput from) {
        return new GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .googleProjectIdName(from.googleProjectIdName())
                .clientEmail(from.clientEmail())
                .logIdName(from.logIdName())
                .privateKey(from.privateKey())
                .active(from.active())
                .id(from.id());
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder googleProjectIdName(final String googleProjectIdName) {
        this.googleProjectIdName = googleProjectIdName;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder clientEmail(final String clientEmail) {
        this.clientEmail = clientEmail;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder logIdName(final String logIdName) {
        this.logIdName = logIdName;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder privateKey(final String privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationUpdateInput build() {
        return new GitLabGoogleCloudLoggingConfigurationUpdateInput(clientMutationId, name, googleProjectIdName, clientEmail, logIdName, privateKey, active, id);
    }
}
