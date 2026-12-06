package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryUpstreamTestConnectionInputBuilder {

    private String clientMutationId;
    private GitLabArtifactRegistryRepositoryFormat format;
    private String url;
    private GitLabArtifactRegistryRemoteCredentialsInput credentials;

    private GitLabArtifactRegistryUpstreamTestConnectionInputBuilder() {}

    public static GitLabArtifactRegistryUpstreamTestConnectionInputBuilder builder() {
        return new GitLabArtifactRegistryUpstreamTestConnectionInputBuilder();
    }

    public static GitLabArtifactRegistryUpstreamTestConnectionInputBuilder builder(final GitLabArtifactRegistryUpstreamTestConnectionInput from) {
        return new GitLabArtifactRegistryUpstreamTestConnectionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .format(from.format())
                .url(from.url())
                .credentials(from.credentials());
    }

    public GitLabArtifactRegistryUpstreamTestConnectionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryUpstreamTestConnectionInputBuilder format(final GitLabArtifactRegistryRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabArtifactRegistryUpstreamTestConnectionInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabArtifactRegistryUpstreamTestConnectionInputBuilder credentials(final GitLabArtifactRegistryRemoteCredentialsInput credentials) {
        this.credentials = credentials;
        return this;
    }

    public GitLabArtifactRegistryUpstreamTestConnectionInput build() {
        return new GitLabArtifactRegistryUpstreamTestConnectionInput(clientMutationId, format, url, credentials);
    }
}
