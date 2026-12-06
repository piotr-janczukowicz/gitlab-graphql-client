package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmDistTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryNpmPackageDetailsSelectorImpl
        implements GitLabArtifactRegistryNpmPackageDetailsSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryNpmPackageDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> distTags(
            final Paging paging, final Function<GitLabArtifactRegistryNpmDistTagSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "distTags",
                child -> selection.apply(new GitLabArtifactRegistryNpmDistTagSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastDownloadedAt() {
        return cursor.scalar("lastDownloadedAt", LeafType.INSTANT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String scope() {
        return cursor.scalar("scope", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabArtifactRegistryNpmPackageDetailsVersionsFilter filter,
            final Function<GitLabArtifactRegistryVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabArtifactRegistryVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "sort",
                        "ArtifactRegistryVersionSort",
                        filter.sort(),
                        GitLabArtifactRegistryVersionSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabArtifactRegistryVersionSelector, R> selection) {
        return versions(
                paging,
                GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable Integer versionsCount() {
        return cursor.scalar("versionsCount", LeafType.INT);
    }
}
