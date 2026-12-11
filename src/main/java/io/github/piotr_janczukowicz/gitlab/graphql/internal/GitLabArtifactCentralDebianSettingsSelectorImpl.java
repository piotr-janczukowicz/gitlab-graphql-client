package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralDebianSettingsSelectorImpl implements GitLabArtifactCentralDebianSettingsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralDebianSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String secondarySigningKeyFingerprint() {
        return cursor.scalar("secondarySigningKeyFingerprint", LeafType.STRING);
    }

    @Override
    public @Nullable String secondarySigningKeyId() {
        return cursor.scalar("secondarySigningKeyId", LeafType.STRING);
    }

    @Override
    public @Nullable String signingKeyFingerprint() {
        return cursor.scalar("signingKeyFingerprint", LeafType.STRING);
    }

    @Override
    public @Nullable String signingKeyId() {
        return cursor.scalar("signingKeyId", LeafType.STRING);
    }
}
