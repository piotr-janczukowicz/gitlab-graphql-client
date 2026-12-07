package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryListCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmDistTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionSelectionSelector;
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

    private static final String TYPE_STRING = "String";
    private static final String TYPE_TIME = "Time";
    private static final String PARAM_FILTER = "filter";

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
                Argument.of("after", TYPE_STRING, paging.cursor()));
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
    public <R extends @Nullable Object> @Nullable R matchingVersionsCount(
            final GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilter filter,
            final Function<GitLabArtifactRegistryListCountSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "matchingVersionsCount",
                child -> selection.apply(new GitLabArtifactRegistryListCountSelectorImpl(child)),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("search", TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R matchingVersionsCount(
            final Function<GitLabArtifactRegistryListCountSelector, R> selection) {
        return matchingVersionsCount(
                GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder.builder()
                        .build(),
                selection);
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
    public <R extends @Nullable Object> @Nullable R versionSelection(
            final GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilter filter,
            final Function<GitLabArtifactRegistryVersionSelectionSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "versionSelection",
                child -> selection.apply(new GitLabArtifactRegistryVersionSelectionSelectorImpl(child)),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of(
                        "sort",
                        "ArtifactRegistryVersionSort",
                        filter.sort(),
                        GitLabArtifactRegistryVersionSort::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R versionSelection(
            final Function<GitLabArtifactRegistryVersionSelectionSelector, R> selection) {
        return versionSelection(
                GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabArtifactRegistryNpmPackageDetailsVersionsFilter filter,
            final Function<GitLabArtifactRegistryVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabArtifactRegistryVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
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
