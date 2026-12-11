package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralUpstreamTestConnectionInputBuilder {

    private String clientMutationId;
    private GitLabArtifactCentralRepositoryFormat format;
    private String url;
    private GitLabArtifactCentralRemoteCredentialsInput credentials;

    private GitLabArtifactCentralUpstreamTestConnectionInputBuilder() {}

    public static GitLabArtifactCentralUpstreamTestConnectionInputBuilder builder() {
        return new GitLabArtifactCentralUpstreamTestConnectionInputBuilder();
    }

    public static GitLabArtifactCentralUpstreamTestConnectionInputBuilder builder(final GitLabArtifactCentralUpstreamTestConnectionInput from) {
        return new GitLabArtifactCentralUpstreamTestConnectionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .format(from.format())
                .url(from.url())
                .credentials(from.credentials());
    }

    public GitLabArtifactCentralUpstreamTestConnectionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralUpstreamTestConnectionInputBuilder format(final GitLabArtifactCentralRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabArtifactCentralUpstreamTestConnectionInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabArtifactCentralUpstreamTestConnectionInputBuilder credentials(final GitLabArtifactCentralRemoteCredentialsInput credentials) {
        this.credentials = credentials;
        return this;
    }

    public GitLabArtifactCentralUpstreamTestConnectionInput build() {
        return new GitLabArtifactCentralUpstreamTestConnectionInput(clientMutationId, format, url, credentials);
    }
}
