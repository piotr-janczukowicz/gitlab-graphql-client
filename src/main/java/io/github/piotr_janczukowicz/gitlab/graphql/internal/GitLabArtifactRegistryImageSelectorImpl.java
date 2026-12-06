package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageManifestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageManifestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageSelector;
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
    public <R extends @Nullable Object> Connection<R> manifests(
            final Paging paging,
            final GitLabArtifactRegistryImageManifestsFilter filter,
            final Function<GitLabArtifactRegistryManifestSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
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
                Argument.of("includeReferrers", "Boolean", filter.includeReferrers()));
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
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
