package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositorySummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositorySummarySettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralUpstreamRepositorySummarySelectorImpl
        implements GitLabArtifactCentralUpstreamRepositorySummarySelector {

    private final Cursor cursor;

    GitLabArtifactCentralUpstreamRepositorySummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public @Nullable GitLabArtifactCentralUpstreamRepositoryKind kind() {
        return cursor.scalar(
                "kind",
                LeafType.ofEnum(
                        GitLabArtifactCentralUpstreamRepositoryKind::of,
                        GitLabArtifactCentralUpstreamRepositoryKind.HOSTED));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R settings(
            final Function<GitLabArtifactCentralUpstreamRepositorySummarySettingsSelector, R> selection) {
        return cursor.object(
                "settings",
                child ->
                        selection.apply(new GitLabArtifactCentralUpstreamRepositorySummarySettingsSelectorImpl(child)));
    }

    @Override
    public @Nullable BigInteger sizeBytes() {
        return cursor.scalar("sizeBytes", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabArtifactCentralRepositoryPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactCentralRepositoryPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabArtifactCentralRepositoryVisibility visibility() {
        return cursor.scalar(
                "visibility",
                LeafType.ofEnum(
                        GitLabArtifactCentralRepositoryVisibility::of,
                        GitLabArtifactCentralRepositoryVisibility.PRIVATE));
    }
}
