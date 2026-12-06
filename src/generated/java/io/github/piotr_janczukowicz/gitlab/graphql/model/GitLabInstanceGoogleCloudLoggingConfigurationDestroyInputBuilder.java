package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder() {}

    public static GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder builder() {
        return new GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder();
    }

    public static GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder builder(final GitLabInstanceGoogleCloudLoggingConfigurationDestroyInput from) {
        return new GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceGoogleCloudLoggingConfigurationDestroyInput build() {
        return new GitLabInstanceGoogleCloudLoggingConfigurationDestroyInput(clientMutationId, id);
    }
}
