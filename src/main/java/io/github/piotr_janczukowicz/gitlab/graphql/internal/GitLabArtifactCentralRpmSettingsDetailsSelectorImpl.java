package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSettingsDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRpmSettingsDetailsSelectorImpl
        implements GitLabArtifactCentralRpmSettingsDetailsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRpmSettingsDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R secondarySigningKey(
            final Function<GitLabArtifactCentralRpmSigningKeySelector, R> selection) {
        return cursor.object(
                "secondarySigningKey",
                child -> selection.apply(new GitLabArtifactCentralRpmSigningKeySelectorImpl(child)));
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
    public <R extends @Nullable Object> @Nullable R signingKey(
            final Function<GitLabArtifactCentralRpmSigningKeySelector, R> selection) {
        return cursor.object(
                "signingKey", child -> selection.apply(new GitLabArtifactCentralRpmSigningKeySelectorImpl(child)));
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
