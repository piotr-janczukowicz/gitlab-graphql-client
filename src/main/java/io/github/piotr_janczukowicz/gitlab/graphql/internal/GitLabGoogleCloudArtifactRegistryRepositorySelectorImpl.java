package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryArtifactsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGoogleCloudArtifactRegistryRepositorySelectorImpl
        implements GitLabGoogleCloudArtifactRegistryRepositorySelector {

    private final Cursor cursor;

    GitLabGoogleCloudArtifactRegistryRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String artifactRegistryRepositoryUrl() {
        return cursor.requiredScalar("artifactRegistryRepositoryUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifacts(
            final Paging paging,
            final GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilter filter,
            final Function<GitLabGoogleCloudArtifactRegistryArtifactSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "artifacts",
                child -> selection.apply(new GitLabGoogleCloudArtifactRegistryArtifactSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "sort",
                        "GoogleCloudArtifactRegistryArtifactsSort",
                        filter.sort(),
                        GitLabGoogleCloudArtifactRegistryArtifactsSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifacts(
            final Paging paging, final Function<GitLabGoogleCloudArtifactRegistryArtifactSelector, R> selection) {
        return artifacts(
                paging,
                GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public String projectId() {
        return cursor.requiredScalar("projectId", LeafType.STRING);
    }

    @Override
    public String repository() {
        return cursor.requiredScalar("repository", LeafType.STRING);
    }
}
