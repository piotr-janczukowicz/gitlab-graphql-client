package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNamespacePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNamespaceStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralSelectorImpl implements GitLabArtifactCentralSelector {
    private static final String PARAM_ID = "id";

    private final Cursor cursor;

    GitLabArtifactCentralSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R debianSigningKey(
            final String id, final Function<GitLabArtifactCentralDebianSigningKeySelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "debianSigningKey",
                child -> selection.apply(new GitLabArtifactCentralDebianSigningKeySelectorImpl(child)),
                Argument.of(PARAM_ID, "ID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> debianSigningKeys(
            final Paging paging, final Function<GitLabArtifactCentralDebianSigningKeySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "debianSigningKeys",
                child -> selection.apply(new GitLabArtifactCentralDebianSigningKeySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rpmSigningKey(
            final String id, final Function<GitLabArtifactCentralRpmSigningKeySelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "rpmSigningKey",
                child -> selection.apply(new GitLabArtifactCentralRpmSigningKeySelectorImpl(child)),
                Argument.of(PARAM_ID, "ID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rpmSigningKeys(
            final Paging paging, final Function<GitLabArtifactCentralRpmSigningKeySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "rpmSigningKeys",
                child -> selection.apply(new GitLabArtifactCentralRpmSigningKeySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String slug() {
        return cursor.scalar("slug", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statistics(
            final Function<GitLabArtifactCentralNamespaceStatisticsSelector, R> selection) {
        return cursor.object(
                "statistics",
                child -> selection.apply(new GitLabArtifactCentralNamespaceStatisticsSelectorImpl(child)));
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
            final Function<GitLabArtifactCentralNamespacePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactCentralNamespacePermissionsSelectorImpl(child)));
    }
}
