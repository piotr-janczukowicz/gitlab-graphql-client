package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRemoteSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryRepositorySelectorImpl implements GitLabArtifactRegistryRepositorySelector {

    private final Cursor cursor;

    GitLabArtifactRegistryRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public BigInteger artifactsCount() {
        return cursor.requiredScalar("artifactsCount", LeafType.BIG_INTEGER);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public BigInteger downloadsCount() {
        return cursor.requiredScalar("downloadsCount", LeafType.BIG_INTEGER);
    }

    @Override
    public GitLabArtifactRegistryRepositoryFormat format() {
        return cursor.requiredScalar(
                "format",
                LeafType.ofEnum(
                        GitLabArtifactRegistryRepositoryFormat::of, GitLabArtifactRegistryRepositoryFormat.DOCKER));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabArtifactRegistryRepositoryKind kind() {
        return cursor.requiredScalar(
                "kind",
                LeafType.ofEnum(GitLabArtifactRegistryRepositoryKind::of, GitLabArtifactRegistryRepositoryKind.HOSTED));
    }

    @Override
    public @Nullable Instant lastUpdatedAt() {
        return cursor.scalar("lastUpdatedAt", LeafType.INSTANT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rpmSettings(
            final Function<GitLabArtifactRegistryRpmSettingsSelector, R> selection) {
        return cursor.object(
                "rpmSettings", child -> selection.apply(new GitLabArtifactRegistryRpmSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R settings(
            final Function<GitLabArtifactRegistryRemoteSettingsSelector, R> selection) {
        return cursor.object(
                "settings", child -> selection.apply(new GitLabArtifactRegistryRemoteSettingsSelectorImpl(child)));
    }

    @Override
    public BigInteger sizeBytes() {
        return cursor.requiredScalar("sizeBytes", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R updatedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("updatedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabArtifactRegistryRepositoryPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactRegistryRepositoryPermissionsSelectorImpl(child)));
    }

    @Override
    public GitLabArtifactRegistryRepositoryVisibility visibility() {
        return cursor.requiredScalar(
                "visibility",
                LeafType.ofEnum(
                        GitLabArtifactRegistryRepositoryVisibility::of,
                        GitLabArtifactRegistryRepositoryVisibility.PRIVATE));
    }
}
