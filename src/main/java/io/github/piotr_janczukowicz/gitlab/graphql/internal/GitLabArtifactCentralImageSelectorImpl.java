package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageManifestSelectionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageManifestSelectionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageManifestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageManifestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageMatchingManifestsCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralListCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestSelectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralImageSelectorImpl implements GitLabArtifactCentralImageSelector {

    private static final String TYPE_TIME = "Time";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_FILTER = "filter";
    private static final String CREATED_AFTER = "createdAfter";
    private static final String CREATED_BEFORE = "createdBefore";
    private static final String INCLUDE_REFERRERS = "includeReferrers";
    private static final String INCLUDE_CHILDREN = "includeChildren";

    private final Cursor cursor;

    GitLabArtifactCentralImageSelectorImpl(final Cursor cursor) {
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
            final GitLabArtifactCentralImageManifestSelectionFilter filter,
            final Function<GitLabArtifactCentralManifestSelectionSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "manifestSelection",
                child -> selection.apply(new GitLabArtifactCentralManifestSelectionSelectorImpl(child)),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(
                        "sort", "ArtifactCentralManifestSort", filter.sort(), GitLabArtifactCentralManifestSort::value),
                Argument.of(INCLUDE_REFERRERS, TYPE_BOOLEAN, filter.includeReferrers()),
                Argument.of(INCLUDE_CHILDREN, TYPE_BOOLEAN, filter.includeChildren()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R manifestSelection(
            final Function<GitLabArtifactCentralManifestSelectionSelector, R> selection) {
        return manifestSelection(
                GitLabArtifactCentralImageManifestSelectionFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> manifests(
            final Paging paging,
            final GitLabArtifactCentralImageManifestsFilter filter,
            final Function<GitLabArtifactCentralManifestSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "manifests",
                child -> selection.apply(new GitLabArtifactCentralManifestSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "sort", "ArtifactCentralManifestSort", filter.sort(), GitLabArtifactCentralManifestSort::value),
                Argument.of(INCLUDE_REFERRERS, TYPE_BOOLEAN, filter.includeReferrers()),
                Argument.of(INCLUDE_CHILDREN, TYPE_BOOLEAN, filter.includeChildren()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> manifests(
            final Paging paging, final Function<GitLabArtifactCentralManifestSelector, R> selection) {
        return manifests(
                paging,
                GitLabArtifactCentralImageManifestsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R matchingManifestsCount(
            final GitLabArtifactCentralImageMatchingManifestsCountFilter filter,
            final Function<GitLabArtifactCentralListCountSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "matchingManifestsCount",
                child -> selection.apply(new GitLabArtifactCentralListCountSelectorImpl(child)),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(INCLUDE_REFERRERS, TYPE_BOOLEAN, filter.includeReferrers()),
                Argument.of(INCLUDE_CHILDREN, TYPE_BOOLEAN, filter.includeChildren()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R matchingManifestsCount(
            final Function<GitLabArtifactCentralListCountSelector, R> selection) {
        return matchingManifestsCount(
                GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
