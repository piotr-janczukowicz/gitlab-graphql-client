package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactRegistryRepositoryUpdateInputBuilder {

    private String clientMutationId;
    private GitLabArtifactCentralRemoteSettingsInput settings;
    private List<String> upstreamRepositoryIds;
    private GitLabArtifactCentralRpmSettingsInput rpmSettings;
    private GitLabArtifactCentralDebianSettingsInput debianSettings;
    private String name;
    private GitLabArtifactCentralRepositoryVisibility visibility;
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
                .debianSettings(from.debianSettings())
                .name(from.name())
                .visibility(from.visibility())
                .description(from.description());
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder settings(final GitLabArtifactCentralRemoteSettingsInput settings) {
        this.settings = settings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder upstreamRepositoryIds(final List<String> upstreamRepositoryIds) {
        this.upstreamRepositoryIds = upstreamRepositoryIds;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder rpmSettings(final GitLabArtifactCentralRpmSettingsInput rpmSettings) {
        this.rpmSettings = rpmSettings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder debianSettings(final GitLabArtifactCentralDebianSettingsInput debianSettings) {
        this.debianSettings = debianSettings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder visibility(final GitLabArtifactCentralRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabArtifactRegistryRepositoryUpdateInput build() {
        return new GitLabArtifactRegistryRepositoryUpdateInput(clientMutationId, settings, upstreamRepositoryIds, rpmSettings, debianSettings, name, visibility, description);
    }
}
