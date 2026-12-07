package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabArtifactRegistryRpmSettingsInputBuilder {

    private String signingKeyId;
    private OptionalNull<String> secondarySigningKeyId;

    private GitLabArtifactRegistryRpmSettingsInputBuilder() {}

    public static GitLabArtifactRegistryRpmSettingsInputBuilder builder() {
        return new GitLabArtifactRegistryRpmSettingsInputBuilder();
    }

    public static GitLabArtifactRegistryRpmSettingsInputBuilder builder(final GitLabArtifactRegistryRpmSettingsInput from) {
        return new GitLabArtifactRegistryRpmSettingsInputBuilder()
                .signingKeyId(from.signingKeyId())
                .secondarySigningKeyId(from.secondarySigningKeyId());
    }

    public GitLabArtifactRegistryRpmSettingsInputBuilder signingKeyId(final String signingKeyId) {
        this.signingKeyId = signingKeyId;
        return this;
    }

    public GitLabArtifactRegistryRpmSettingsInputBuilder secondarySigningKeyId(final OptionalNull<String> secondarySigningKeyId) {
        this.secondarySigningKeyId = secondarySigningKeyId;
        return this;
    }

    public GitLabArtifactRegistryRpmSettingsInput build() {
        return new GitLabArtifactRegistryRpmSettingsInput(signingKeyId, secondarySigningKeyId);
    }
}
