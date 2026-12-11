package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralGoPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralGoPackageVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralGoPackageVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralGoPackageSelectorImpl implements GitLabArtifactCentralGoPackageSelector {

    private final Cursor cursor;

    GitLabArtifactCentralGoPackageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabArtifactCentralGoPackageVersionsFilter filter,
            final Function<GitLabArtifactCentralVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabArtifactCentralVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "sort", "ArtifactCentralVersionSort", filter.sort(), GitLabArtifactCentralVersionSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabArtifactCentralVersionSelector, R> selection) {
        return versions(
                paging,
                GitLabArtifactCentralGoPackageVersionsFilterBuilder.builder().build(),
                selection);
    }
}
