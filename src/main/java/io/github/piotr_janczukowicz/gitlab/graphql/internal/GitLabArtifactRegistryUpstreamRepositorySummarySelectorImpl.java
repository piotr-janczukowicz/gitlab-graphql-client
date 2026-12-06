package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositorySummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryUpstreamRepositorySummarySelectorImpl
        implements GitLabArtifactRegistryUpstreamRepositorySummarySelector {

    private final Cursor cursor;

    GitLabArtifactRegistryUpstreamRepositorySummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public @Nullable GitLabArtifactRegistryUpstreamRepositoryKind kind() {
        return cursor.scalar(
                "kind",
                LeafType.ofEnum(
                        GitLabArtifactRegistryUpstreamRepositoryKind::of,
                        GitLabArtifactRegistryUpstreamRepositoryKind.HOSTED));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R settings(
            final Function<GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelector, R> selection) {
        return cursor.object(
                "settings",
                child -> selection.apply(
                        new GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelectorImpl(child)));
    }

    @Override
    public @Nullable BigInteger sizeBytes() {
        return cursor.scalar("sizeBytes", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabArtifactRegistryRepositoryPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactRegistryRepositoryPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabArtifactRegistryRepositoryVisibility visibility() {
        return cursor.scalar(
                "visibility",
                LeafType.ofEnum(
                        GitLabArtifactRegistryRepositoryVisibility::of,
                        GitLabArtifactRegistryRepositoryVisibility.PRIVATE));
    }
}
