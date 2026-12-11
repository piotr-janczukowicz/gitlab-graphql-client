package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactRegistryRepositoryCreateInputBuilder {

    private String clientMutationId;
    private GitLabArtifactCentralRemoteSettingsInput settings;
    private List<String> upstreamRepositoryIds;
    private GitLabArtifactCentralRpmSettingsInput rpmSettings;
    private GitLabArtifactCentralDebianSettingsInput debianSettings;
    private String name;
    private GitLabArtifactCentralRepositoryFormat format;
    private GitLabArtifactCentralRepositoryKind kind;
    private GitLabArtifactCentralRepositoryVisibility visibility;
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
                .debianSettings(from.debianSettings())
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

    public GitLabArtifactRegistryRepositoryCreateInputBuilder settings(final GitLabArtifactCentralRemoteSettingsInput settings) {
        this.settings = settings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder upstreamRepositoryIds(final List<String> upstreamRepositoryIds) {
        this.upstreamRepositoryIds = upstreamRepositoryIds;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder rpmSettings(final GitLabArtifactCentralRpmSettingsInput rpmSettings) {
        this.rpmSettings = rpmSettings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder debianSettings(final GitLabArtifactCentralDebianSettingsInput debianSettings) {
        this.debianSettings = debianSettings;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder format(final GitLabArtifactCentralRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder kind(final GitLabArtifactCentralRepositoryKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder visibility(final GitLabArtifactCentralRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabArtifactRegistryRepositoryCreateInput build() {
        return new GitLabArtifactRegistryRepositoryCreateInput(clientMutationId, settings, upstreamRepositoryIds, rpmSettings, debianSettings, name, format, kind, visibility, description);
    }
}
