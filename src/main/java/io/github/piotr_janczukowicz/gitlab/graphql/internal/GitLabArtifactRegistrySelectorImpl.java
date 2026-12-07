package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNamespacePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNamespaceStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSigningKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistrySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistrySelectorImpl implements GitLabArtifactRegistrySelector {

    private final Cursor cursor;

    GitLabArtifactRegistrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rpmSigningKeys(
            final Paging paging, final Function<GitLabArtifactRegistryRpmSigningKeySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "rpmSigningKeys",
                child -> selection.apply(new GitLabArtifactRegistryRpmSigningKeySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String slug() {
        return cursor.scalar("slug", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statistics(
            final Function<GitLabArtifactRegistryNamespaceStatisticsSelector, R> selection) {
        return cursor.object(
                "statistics",
                child -> selection.apply(new GitLabArtifactRegistryNamespaceStatisticsSelectorImpl(child)));
    }

    @Override
    public String status() {
        return cursor.requiredScalar("status", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate suspensionDate() {
        return cursor.scalar("suspensionDate", LeafType.LOCAL_DATE);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabArtifactRegistryNamespacePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactRegistryNamespacePermissionsSelectorImpl(child)));
    }
}
