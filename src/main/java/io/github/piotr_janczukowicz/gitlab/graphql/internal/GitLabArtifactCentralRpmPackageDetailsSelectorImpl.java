package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmPackageDetailsVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRpmPackageDetailsSelectorImpl
        implements GitLabArtifactCentralRpmPackageDetailsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRpmPackageDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> architectures() {
        return cursor.scalarList("architectures", LeafType.STRING);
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
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabArtifactCentralRpmPackageDetailsVersionsFilter filter,
            final Function<GitLabArtifactCentralVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabArtifactCentralVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "sort", "ArtifactCentralVersionSort", filter.sort(), GitLabArtifactCentralVersionSort::value),
                Argument.of("architecture", "String", filter.architecture()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabArtifactCentralVersionSelector, R> selection) {
        return versions(
                paging,
                GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable Integer versionsCount() {
        return cursor.scalar("versionsCount", LeafType.INT);
    }
}
