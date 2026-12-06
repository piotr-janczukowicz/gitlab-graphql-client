package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateDependencyProxyPackagesSettingsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private Boolean enabled;
    private String mavenExternalRegistryUrl;
    private String mavenExternalRegistryUsername;
    private String mavenExternalRegistryPassword;

    private GitLabUpdateDependencyProxyPackagesSettingsInputBuilder() {}

    public static GitLabUpdateDependencyProxyPackagesSettingsInputBuilder builder() {
        return new GitLabUpdateDependencyProxyPackagesSettingsInputBuilder();
    }

    public static GitLabUpdateDependencyProxyPackagesSettingsInputBuilder builder(final GitLabUpdateDependencyProxyPackagesSettingsInput from) {
        return new GitLabUpdateDependencyProxyPackagesSettingsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .enabled(from.enabled())
                .mavenExternalRegistryUrl(from.mavenExternalRegistryUrl())
                .mavenExternalRegistryUsername(from.mavenExternalRegistryUsername())
                .mavenExternalRegistryPassword(from.mavenExternalRegistryPassword());
    }

    public GitLabUpdateDependencyProxyPackagesSettingsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateDependencyProxyPackagesSettingsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUpdateDependencyProxyPackagesSettingsInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabUpdateDependencyProxyPackagesSettingsInputBuilder mavenExternalRegistryUrl(final String mavenExternalRegistryUrl) {
        this.mavenExternalRegistryUrl = mavenExternalRegistryUrl;
        return this;
    }

    public GitLabUpdateDependencyProxyPackagesSettingsInputBuilder mavenExternalRegistryUsername(final String mavenExternalRegistryUsername) {
        this.mavenExternalRegistryUsername = mavenExternalRegistryUsername;
        return this;
    }

    public GitLabUpdateDependencyProxyPackagesSettingsInputBuilder mavenExternalRegistryPassword(final String mavenExternalRegistryPassword) {
        this.mavenExternalRegistryPassword = mavenExternalRegistryPassword;
        return this;
    }

    public GitLabUpdateDependencyProxyPackagesSettingsInput build() {
        return new GitLabUpdateDependencyProxyPackagesSettingsInput(clientMutationId, projectPath, enabled, mavenExternalRegistryUrl, mavenExternalRegistryUsername, mavenExternalRegistryPassword);
    }
}
