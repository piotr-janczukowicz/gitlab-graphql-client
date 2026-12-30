package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralArtifactFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRemoteSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRepositorySelectorImpl implements GitLabArtifactCentralRepositorySelector {

    private final Cursor cursor;

    GitLabArtifactCentralRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitLabArtifactCentralArtifactFilter> artifactFilters() {
        return cursor.requiredScalarList(
                "artifactFilters",
                LeafType.ofEnum(GitLabArtifactCentralArtifactFilter::of, GitLabArtifactCentralArtifactFilter.NAME));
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
    public <R extends @Nullable Object> @Nullable R debianSettings(
            final Function<GitLabArtifactCentralDebianSettingsSelector, R> selection) {
        return cursor.object(
                "debianSettings", child -> selection.apply(new GitLabArtifactCentralDebianSettingsSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger downloadsCount() {
        return cursor.scalar("downloadsCount", LeafType.BIG_INTEGER);
    }

    @Override
    public GitLabArtifactCentralRepositoryFormat format() {
        return cursor.requiredScalar(
                "format",
                LeafType.ofEnum(
                        GitLabArtifactCentralRepositoryFormat::of, GitLabArtifactCentralRepositoryFormat.DOCKER));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabArtifactCentralRepositoryKind kind() {
        return cursor.requiredScalar(
                "kind",
                LeafType.ofEnum(GitLabArtifactCentralRepositoryKind::of, GitLabArtifactCentralRepositoryKind.HOSTED));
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
            final Function<GitLabArtifactCentralRpmSettingsSelector, R> selection) {
        return cursor.object(
                "rpmSettings", child -> selection.apply(new GitLabArtifactCentralRpmSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R settings(
            final Function<GitLabArtifactCentralRemoteSettingsSelector, R> selection) {
        return cursor.object(
                "settings", child -> selection.apply(new GitLabArtifactCentralRemoteSettingsSelectorImpl(child)));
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
            final Function<GitLabArtifactCentralRepositoryPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactCentralRepositoryPermissionsSelectorImpl(child)));
    }

    @Override
    public GitLabArtifactCentralRepositoryVisibility visibility() {
        return cursor.requiredScalar(
                "visibility",
                LeafType.ofEnum(
                        GitLabArtifactCentralRepositoryVisibility::of,
                        GitLabArtifactCentralRepositoryVisibility.PRIVATE));
    }
}
