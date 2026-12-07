package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageManifestSelectionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageManifestSelectionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageManifestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageManifestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageMatchingManifestsCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryListCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestSelectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryImageSelectorImpl implements GitLabArtifactRegistryImageSelector {

    private static final String TYPE_TIME = "Time";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_FILTER = "filter";
    private static final String INCLUDE_REFERRERS = "includeReferrers";

    private final Cursor cursor;

    GitLabArtifactRegistryImageSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R manifestSelection(
            final GitLabArtifactRegistryImageManifestSelectionFilter filter,
            final Function<GitLabArtifactRegistryManifestSelectionSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "manifestSelection",
                child -> selection.apply(new GitLabArtifactRegistryManifestSelectionSelectorImpl(child)),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of(
                        "sort",
                        "ArtifactRegistryManifestSort",
                        filter.sort(),
                        GitLabArtifactRegistryManifestSort::value),
                Argument.of(INCLUDE_REFERRERS, TYPE_BOOLEAN, filter.includeReferrers()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R manifestSelection(
            final Function<GitLabArtifactRegistryManifestSelectionSelector, R> selection) {
        return manifestSelection(
                GitLabArtifactRegistryImageManifestSelectionFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> manifests(
            final Paging paging,
            final GitLabArtifactRegistryImageManifestsFilter filter,
            final Function<GitLabArtifactRegistryManifestSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "manifests",
                child -> selection.apply(new GitLabArtifactRegistryManifestSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "sort",
                        "ArtifactRegistryManifestSort",
                        filter.sort(),
                        GitLabArtifactRegistryManifestSort::value),
                Argument.of(INCLUDE_REFERRERS, TYPE_BOOLEAN, filter.includeReferrers()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> manifests(
            final Paging paging, final Function<GitLabArtifactRegistryManifestSelector, R> selection) {
        return manifests(
                paging,
                GitLabArtifactRegistryImageManifestsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R matchingManifestsCount(
            final GitLabArtifactRegistryImageMatchingManifestsCountFilter filter,
            final Function<GitLabArtifactRegistryListCountSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "matchingManifestsCount",
                child -> selection.apply(new GitLabArtifactRegistryListCountSelectorImpl(child)),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of(INCLUDE_REFERRERS, TYPE_BOOLEAN, filter.includeReferrers()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R matchingManifestsCount(
            final Function<GitLabArtifactRegistryListCountSelector, R> selection) {
        return matchingManifestsCount(
                GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
