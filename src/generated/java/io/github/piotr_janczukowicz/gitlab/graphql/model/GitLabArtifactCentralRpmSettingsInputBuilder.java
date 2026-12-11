package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabArtifactCentralRpmSettingsInputBuilder {

    private String signingKeyId;
    private OptionalNull<String> secondarySigningKeyId;

    private GitLabArtifactCentralRpmSettingsInputBuilder() {}

    public static GitLabArtifactCentralRpmSettingsInputBuilder builder() {
        return new GitLabArtifactCentralRpmSettingsInputBuilder();
    }

    public static GitLabArtifactCentralRpmSettingsInputBuilder builder(final GitLabArtifactCentralRpmSettingsInput from) {
        return new GitLabArtifactCentralRpmSettingsInputBuilder()
                .signingKeyId(from.signingKeyId())
                .secondarySigningKeyId(from.secondarySigningKeyId());
    }

    public GitLabArtifactCentralRpmSettingsInputBuilder signingKeyId(final String signingKeyId) {
        this.signingKeyId = signingKeyId;
        return this;
    }

    public GitLabArtifactCentralRpmSettingsInputBuilder secondarySigningKeyId(final OptionalNull<String> secondarySigningKeyId) {
        this.secondarySigningKeyId = secondarySigningKeyId;
        return this;
    }

    public GitLabArtifactCentralRpmSettingsInput build() {
        return new GitLabArtifactCentralRpmSettingsInput(signingKeyId, secondarySigningKeyId);
    }
}
