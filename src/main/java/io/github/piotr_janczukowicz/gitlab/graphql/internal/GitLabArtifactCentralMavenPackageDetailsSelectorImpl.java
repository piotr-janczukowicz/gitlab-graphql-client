package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralListCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageDetailsVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSelectionSelector;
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

final class GitLabArtifactCentralMavenPackageDetailsSelectorImpl
        implements GitLabArtifactCentralMavenPackageDetailsSelector {

    private static final String TYPE_TIME = "Time";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_FILTER = "filter";
    private static final String CREATED_AFTER = "createdAfter";
    private static final String CREATED_BEFORE = "createdBefore";
    private static final String SEARCH = "search";

    private final Cursor cursor;

    GitLabArtifactCentralMavenPackageDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String artifactId() {
        return cursor.requiredScalar("artifactId", LeafType.STRING);
    }

    @Override
    public String groupId() {
        return cursor.requiredScalar("groupId", LeafType.STRING);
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
            final GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilter filter,
            final Function<GitLabArtifactCentralListCountSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "matchingVersionsCount",
                child -> selection.apply(new GitLabArtifactCentralListCountSelectorImpl(child)),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R matchingVersionsCount(
            final Function<GitLabArtifactCentralListCountSelector, R> selection) {
        return matchingVersionsCount(
                GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R versionSelection(
            final GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilter filter,
            final Function<GitLabArtifactCentralVersionSelectionSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "versionSelection",
                child -> selection.apply(new GitLabArtifactCentralVersionSelectionSelectorImpl(child)),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        "sort", "ArtifactCentralVersionSort", filter.sort(), GitLabArtifactCentralVersionSort::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R versionSelection(
            final Function<GitLabArtifactCentralVersionSelectionSelector, R> selection) {
        return versionSelection(
                GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabArtifactCentralMavenPackageDetailsVersionsFilter filter,
            final Function<GitLabArtifactCentralVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabArtifactCentralVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of(
                        "sort", "ArtifactCentralVersionSort", filter.sort(), GitLabArtifactCentralVersionSort::value),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of(CREATED_BEFORE, TYPE_TIME, filter.createdBefore()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabArtifactCentralVersionSelector, R> selection) {
        return versions(
                paging,
                GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder.builder()
                        .build(),
                selection);
    }
}
