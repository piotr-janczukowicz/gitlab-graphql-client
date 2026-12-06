package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceEnvironmentHealthSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceHealth;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdServiceEnvironmentHealthSelectorImpl implements GitLabCdServiceEnvironmentHealthSelector {

    private final Cursor cursor;

    GitLabCdServiceEnvironmentHealthSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployedVersions(
            final Paging paging, final Function<GitLabCdVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "deployedVersions",
                child -> selection.apply(new GitLabCdVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabCdEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabCdEnvironmentSelectorImpl(child)));
    }

    @Override
    public GitLabCdServiceHealth health() {
        return cursor.requiredScalar(
                "health", LeafType.ofEnum(GitLabCdServiceHealth::of, GitLabCdServiceHealth.UNKNOWN));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public Instant observedAt() {
        return cursor.requiredScalar("observedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R service(final Function<GitLabCdServiceSelector, R> selection) {
        return cursor.object("service", child -> selection.apply(new GitLabCdServiceSelectorImpl(child)));
    }
}
