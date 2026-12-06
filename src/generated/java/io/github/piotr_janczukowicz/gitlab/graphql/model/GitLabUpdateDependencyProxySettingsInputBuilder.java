package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateDependencyProxySettingsInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private Boolean enabled;
    private String identity;
    private String secret;

    private GitLabUpdateDependencyProxySettingsInputBuilder() {}

    public static GitLabUpdateDependencyProxySettingsInputBuilder builder() {
        return new GitLabUpdateDependencyProxySettingsInputBuilder();
    }

    public static GitLabUpdateDependencyProxySettingsInputBuilder builder(final GitLabUpdateDependencyProxySettingsInput from) {
        return new GitLabUpdateDependencyProxySettingsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .enabled(from.enabled())
                .identity(from.identity())
                .secret(from.secret());
    }

    public GitLabUpdateDependencyProxySettingsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateDependencyProxySettingsInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabUpdateDependencyProxySettingsInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabUpdateDependencyProxySettingsInputBuilder identity(final String identity) {
        this.identity = identity;
        return this;
    }

    public GitLabUpdateDependencyProxySettingsInputBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitLabUpdateDependencyProxySettingsInput build() {
        return new GitLabUpdateDependencyProxySettingsInput(clientMutationId, groupPath, enabled, identity, secret);
    }
}
