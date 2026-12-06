package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiStageSelectorImpl implements GitLabCiStageSelector {

    private final Cursor cursor;

    GitLabCiStageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R detailedStatus(
            final Function<GitLabDetailedStatusSelector, R> selection) {
        return cursor.object("detailedStatus", child -> selection.apply(new GitLabDetailedStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging, final Function<GitLabCiGroupSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "groups",
                child -> selection.apply(new GitLabCiGroupSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobs(
            final Paging paging, final Function<GitLabCiJobSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "jobs",
                child -> selection.apply(new GitLabCiJobSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }
}
