package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRemoteCredentialsInputBuilder {

    private String username;
    private String password;
    private String authToken;

    private GitLabArtifactCentralRemoteCredentialsInputBuilder() {}

    public static GitLabArtifactCentralRemoteCredentialsInputBuilder builder() {
        return new GitLabArtifactCentralRemoteCredentialsInputBuilder();
    }

    public static GitLabArtifactCentralRemoteCredentialsInputBuilder builder(final GitLabArtifactCentralRemoteCredentialsInput from) {
        return new GitLabArtifactCentralRemoteCredentialsInputBuilder()
                .username(from.username())
                .password(from.password())
                .authToken(from.authToken());
    }

    public GitLabArtifactCentralRemoteCredentialsInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabArtifactCentralRemoteCredentialsInputBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabArtifactCentralRemoteCredentialsInputBuilder authToken(final String authToken) {
        this.authToken = authToken;
        return this;
    }

    public GitLabArtifactCentralRemoteCredentialsInput build() {
        return new GitLabArtifactCentralRemoteCredentialsInput(username, password, authToken);
    }
}
