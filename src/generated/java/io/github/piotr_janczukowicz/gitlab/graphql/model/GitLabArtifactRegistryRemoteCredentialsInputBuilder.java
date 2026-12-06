package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRemoteCredentialsInputBuilder {

    private String username;
    private String password;
    private String authToken;

    private GitLabArtifactRegistryRemoteCredentialsInputBuilder() {}

    public static GitLabArtifactRegistryRemoteCredentialsInputBuilder builder() {
        return new GitLabArtifactRegistryRemoteCredentialsInputBuilder();
    }

    public static GitLabArtifactRegistryRemoteCredentialsInputBuilder builder(final GitLabArtifactRegistryRemoteCredentialsInput from) {
        return new GitLabArtifactRegistryRemoteCredentialsInputBuilder()
                .username(from.username())
                .password(from.password())
                .authToken(from.authToken());
    }

    public GitLabArtifactRegistryRemoteCredentialsInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabArtifactRegistryRemoteCredentialsInputBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabArtifactRegistryRemoteCredentialsInputBuilder authToken(final String authToken) {
        this.authToken = authToken;
        return this;
    }

    public GitLabArtifactRegistryRemoteCredentialsInput build() {
        return new GitLabArtifactRegistryRemoteCredentialsInput(username, password, authToken);
    }
}
