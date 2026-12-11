package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabArtifactCentralDebianSettingsInputBuilder {

    private String signingKeyId;
    private OptionalNull<String> secondarySigningKeyId;

    private GitLabArtifactCentralDebianSettingsInputBuilder() {}

    public static GitLabArtifactCentralDebianSettingsInputBuilder builder() {
        return new GitLabArtifactCentralDebianSettingsInputBuilder();
    }

    public static GitLabArtifactCentralDebianSettingsInputBuilder builder(final GitLabArtifactCentralDebianSettingsInput from) {
        return new GitLabArtifactCentralDebianSettingsInputBuilder()
                .signingKeyId(from.signingKeyId())
                .secondarySigningKeyId(from.secondarySigningKeyId());
    }

    public GitLabArtifactCentralDebianSettingsInputBuilder signingKeyId(final String signingKeyId) {
        this.signingKeyId = signingKeyId;
        return this;
    }

    public GitLabArtifactCentralDebianSettingsInputBuilder secondarySigningKeyId(final OptionalNull<String> secondarySigningKeyId) {
        this.secondarySigningKeyId = secondarySigningKeyId;
        return this;
    }

    public GitLabArtifactCentralDebianSettingsInput build() {
        return new GitLabArtifactCentralDebianSettingsInput(signingKeyId, secondarySigningKeyId);
    }
}
