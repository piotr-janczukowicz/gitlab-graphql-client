package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEnvironmentUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String description;
    private String externalUrl;
    private GitLabDeploymentTier tier;
    private String clusterAgentId;
    private String kubernetesNamespace;
    private String fluxResourcePath;
    private GitLabAutoStopSetting autoStopSetting;

    private GitLabEnvironmentUpdateInputBuilder() {}

    public static GitLabEnvironmentUpdateInputBuilder builder() {
        return new GitLabEnvironmentUpdateInputBuilder();
    }

    public static GitLabEnvironmentUpdateInputBuilder builder(final GitLabEnvironmentUpdateInput from) {
        return new GitLabEnvironmentUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .description(from.description())
                .externalUrl(from.externalUrl())
                .tier(from.tier())
                .clusterAgentId(from.clusterAgentId())
                .kubernetesNamespace(from.kubernetesNamespace())
                .fluxResourcePath(from.fluxResourcePath())
                .autoStopSetting(from.autoStopSetting());
    }

    public GitLabEnvironmentUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEnvironmentUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEnvironmentUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabEnvironmentUpdateInputBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabEnvironmentUpdateInputBuilder tier(final GitLabDeploymentTier tier) {
        this.tier = tier;
        return this;
    }

    public GitLabEnvironmentUpdateInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabEnvironmentUpdateInputBuilder kubernetesNamespace(final String kubernetesNamespace) {
        this.kubernetesNamespace = kubernetesNamespace;
        return this;
    }

    public GitLabEnvironmentUpdateInputBuilder fluxResourcePath(final String fluxResourcePath) {
        this.fluxResourcePath = fluxResourcePath;
        return this;
    }

    public GitLabEnvironmentUpdateInputBuilder autoStopSetting(final GitLabAutoStopSetting autoStopSetting) {
        this.autoStopSetting = autoStopSetting;
        return this;
    }

    public GitLabEnvironmentUpdateInput build() {
        return new GitLabEnvironmentUpdateInput(clientMutationId, id, description, externalUrl, tier, clusterAgentId, kubernetesNamespace, fluxResourcePath, autoStopSetting);
    }
}
