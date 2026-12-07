package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactRegistryRepositoryUpdateInputBuilder {

    private String clientMutationId;
    private GitLabArtifactRegistryRemoteSettingsInput settings;
    private List<String> upstreamRepositoryIds;
    private GitLabArtifactRegistryRpmSettingsInput rpmSettings;
    private String name;
    private GitLabArtifactRegistryRepositoryVisibility visibility;
    private String description;

    private GitLabArtifactRegistryRepositoryUpdateInputBuilder() {}

    public static GitLabArtifactRegistryRepositoryUpdateInputBuilder builder() {
        return new GitLabArtifactRegistryRepositoryUpdateInputBuilder();
    }

    public static GitLabArtifactRegistryRepositoryUpdateInputBuilder builder(final GitLabArtifactRegistryRepositoryUpdateInput from) {
        return new GitLabArtifactRegistryRepositoryUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .settings(from.settings())
                .upstreamRepositoryIds(from.upstreamRepositoryIds())
                .rpmSettings(from.rpmSettings())
                .name(from.name())
                .visibility(from.visibility())
                .description(from.description());
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder settings(final GitLabArtifactRegistryRemoteSettingsInput settings) {
        this.settings = settings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder upstreamRepositoryIds(final List<String> upstreamRepositoryIds) {
        this.upstreamRepositoryIds = upstreamRepositoryIds;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder rpmSettings(final GitLabArtifactRegistryRpmSettingsInput rpmSettings) {
        this.rpmSettings = rpmSettings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder visibility(final GitLabArtifactRegistryRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInput build() {
        return new GitLabArtifactRegistryRepositoryUpdateInput(clientMutationId, settings, upstreamRepositoryIds, rpmSettings, name, visibility, description);
    }
}
