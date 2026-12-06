package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEnvironmentCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private String description;
    private String externalUrl;
    private GitLabDeploymentTier tier;
    private String clusterAgentId;
    private String kubernetesNamespace;
    private String fluxResourcePath;
    private GitLabAutoStopSetting autoStopSetting;

    private GitLabEnvironmentCreateInputBuilder() {}

    public static GitLabEnvironmentCreateInputBuilder builder() {
        return new GitLabEnvironmentCreateInputBuilder();
    }

    public static GitLabEnvironmentCreateInputBuilder builder(final GitLabEnvironmentCreateInput from) {
        return new GitLabEnvironmentCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .description(from.description())
                .externalUrl(from.externalUrl())
                .tier(from.tier())
                .clusterAgentId(from.clusterAgentId())
                .kubernetesNamespace(from.kubernetesNamespace())
                .fluxResourcePath(from.fluxResourcePath())
                .autoStopSetting(from.autoStopSetting());
    }

    public GitLabEnvironmentCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder tier(final GitLabDeploymentTier tier) {
        this.tier = tier;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder kubernetesNamespace(final String kubernetesNamespace) {
        this.kubernetesNamespace = kubernetesNamespace;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder fluxResourcePath(final String fluxResourcePath) {
        this.fluxResourcePath = fluxResourcePath;
        return this;
    }

    public GitLabEnvironmentCreateInputBuilder autoStopSetting(final GitLabAutoStopSetting autoStopSetting) {
        this.autoStopSetting = autoStopSetting;
        return this;
    }

    public GitLabEnvironmentCreateInput build() {
        return new GitLabEnvironmentCreateInput(clientMutationId, projectPath, name, description, externalUrl, tier, clusterAgentId, kubernetesNamespace, fluxResourcePath, autoStopSetting);
    }
}
