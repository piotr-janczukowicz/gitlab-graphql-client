package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactCentralRepositoryCreateInputBuilder {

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

    private GitLabArtifactCentralRepositoryCreateInputBuilder() {}

    public static GitLabArtifactCentralRepositoryCreateInputBuilder builder() {
        return new GitLabArtifactCentralRepositoryCreateInputBuilder();
    }

    public static GitLabArtifactCentralRepositoryCreateInputBuilder builder(final GitLabArtifactCentralRepositoryCreateInput from) {
        return new GitLabArtifactCentralRepositoryCreateInputBuilder()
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

    public GitLabArtifactCentralRepositoryCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder settings(final GitLabArtifactCentralRemoteSettingsInput settings) {
        this.settings = settings;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder upstreamRepositoryIds(final List<String> upstreamRepositoryIds) {
        this.upstreamRepositoryIds = upstreamRepositoryIds;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder rpmSettings(final GitLabArtifactCentralRpmSettingsInput rpmSettings) {
        this.rpmSettings = rpmSettings;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder debianSettings(final GitLabArtifactCentralDebianSettingsInput debianSettings) {
        this.debianSettings = debianSettings;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder format(final GitLabArtifactCentralRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder kind(final GitLabArtifactCentralRepositoryKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder visibility(final GitLabArtifactCentralRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabArtifactCentralRepositoryCreateInput build() {
        return new GitLabArtifactCentralRepositoryCreateInput(clientMutationId, settings, upstreamRepositoryIds, rpmSettings, debianSettings, name, format, kind, visibility, description);
    }
}
