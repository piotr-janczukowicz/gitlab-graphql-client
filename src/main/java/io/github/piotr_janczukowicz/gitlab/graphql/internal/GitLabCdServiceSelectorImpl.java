package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdArtifactSourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceEnvironmentHealthSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdServiceSelectorImpl implements GitLabCdServiceSelector {

    private final Cursor cursor;

    GitLabCdServiceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R application(final Function<GitLabCdApplicationSelector, R> selection) {
        return cursor.requiredObject(
                "application", child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactSources(
            final Paging paging, final Function<GitLabCdArtifactSourceSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "artifactSources",
                child -> selection.apply(new GitLabCdArtifactSourceSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastDeployedAt() {
        return cursor.scalar("lastDeployedAt", LeafType.INSTANT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> serviceEnvironmentHealths(
            final Paging paging, final Function<GitLabCdServiceEnvironmentHealthSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "serviceEnvironmentHealths",
                child -> selection.apply(new GitLabCdServiceEnvironmentHealthSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
