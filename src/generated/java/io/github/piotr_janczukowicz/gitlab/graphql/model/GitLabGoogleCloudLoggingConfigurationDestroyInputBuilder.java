package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder() {}

    public static GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder builder() {
        return new GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder();
    }

    public static GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder builder(final GitLabGoogleCloudLoggingConfigurationDestroyInput from) {
        return new GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGoogleCloudLoggingConfigurationDestroyInput build() {
        return new GitLabGoogleCloudLoggingConfigurationDestroyInput(clientMutationId, id);
    }
}
