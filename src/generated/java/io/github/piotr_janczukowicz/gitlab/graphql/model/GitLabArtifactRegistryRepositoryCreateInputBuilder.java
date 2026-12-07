package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactRegistryRepositoryCreateInputBuilder {

    private String clientMutationId;
    private GitLabArtifactRegistryRemoteSettingsInput settings;
    private List<String> upstreamRepositoryIds;
    private GitLabArtifactRegistryRpmSettingsInput rpmSettings;
    private String name;
    private GitLabArtifactRegistryRepositoryFormat format;
    private GitLabArtifactRegistryRepositoryKind kind;
    private GitLabArtifactRegistryRepositoryVisibility visibility;
    private String description;

    private GitLabArtifactRegistryRepositoryCreateInputBuilder() {}

    public static GitLabArtifactRegistryRepositoryCreateInputBuilder builder() {
        return new GitLabArtifactRegistryRepositoryCreateInputBuilder();
    }

    public static GitLabArtifactRegistryRepositoryCreateInputBuilder builder(final GitLabArtifactRegistryRepositoryCreateInput from) {
        return new GitLabArtifactRegistryRepositoryCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .settings(from.settings())
                .upstreamRepositoryIds(from.upstreamRepositoryIds())
                .rpmSettings(from.rpmSettings())
                .name(from.name())
                .format(from.format())
                .kind(from.kind())
                .visibility(from.visibility())
                .description(from.description());
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder settings(final GitLabArtifactRegistryRemoteSettingsInput settings) {
        this.settings = settings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder upstreamRepositoryIds(final List<String> upstreamRepositoryIds) {
        this.upstreamRepositoryIds = upstreamRepositoryIds;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder rpmSettings(final GitLabArtifactRegistryRpmSettingsInput rpmSettings) {
        this.rpmSettings = rpmSettings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder format(final GitLabArtifactRegistryRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder kind(final GitLabArtifactRegistryRepositoryKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder visibility(final GitLabArtifactRegistryRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInput build() {
        return new GitLabArtifactRegistryRepositoryCreateInput(clientMutationId, settings, upstreamRepositoryIds, rpmSettings, name, format, kind, visibility, description);
    }
}
