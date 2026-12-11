package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactCentralRepositoryUpdateInputBuilder {

    private String clientMutationId;
    private GitLabArtifactCentralRemoteSettingsInput settings;
    private List<String> upstreamRepositoryIds;
    private GitLabArtifactCentralRpmSettingsInput rpmSettings;
    private GitLabArtifactCentralDebianSettingsInput debianSettings;
    private String name;
    private GitLabArtifactCentralRepositoryVisibility visibility;
    private String description;

    private GitLabArtifactCentralRepositoryUpdateInputBuilder() {}

    public static GitLabArtifactCentralRepositoryUpdateInputBuilder builder() {
        return new GitLabArtifactCentralRepositoryUpdateInputBuilder();
    }

    public static GitLabArtifactCentralRepositoryUpdateInputBuilder builder(final GitLabArtifactCentralRepositoryUpdateInput from) {
        return new GitLabArtifactCentralRepositoryUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .settings(from.settings())
                .upstreamRepositoryIds(from.upstreamRepositoryIds())
                .rpmSettings(from.rpmSettings())
                .debianSettings(from.debianSettings())
                .name(from.name())
                .visibility(from.visibility())
                .description(from.description());
    }

    public GitLabArtifactCentralRepositoryUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRepositoryUpdateInputBuilder settings(final GitLabArtifactCentralRemoteSettingsInput settings) {
        this.settings = settings;
        return this;
    }

    public GitLabArtifactCentralRepositoryUpdateInputBuilder upstreamRepositoryIds(final List<String> upstreamRepositoryIds) {
        this.upstreamRepositoryIds = upstreamRepositoryIds;
        return this;
    }

    public GitLabArtifactCentralRepositoryUpdateInputBuilder rpmSettings(final GitLabArtifactCentralRpmSettingsInput rpmSettings) {
        this.rpmSettings = rpmSettings;
        return this;
    }

    public GitLabArtifactCentralRepositoryUpdateInputBuilder debianSettings(final GitLabArtifactCentralDebianSettingsInput debianSettings) {
        this.debianSettings = debianSettings;
        return this;
    }

    public GitLabArtifactCentralRepositoryUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralRepositoryUpdateInputBuilder visibility(final GitLabArtifactCentralRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabArtifactCentralRepositoryUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabArtifactCentralRepositoryUpdateInput build() {
        return new GitLabArtifactCentralRepositoryUpdateInput(clientMutationId, settings, upstreamRepositoryIds, rpmSettings, debianSettings, name, visibility, description);
    }
}
