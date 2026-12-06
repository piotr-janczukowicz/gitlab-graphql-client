package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeAllowlistEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeAllowlistSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobTokenScopeAllowlistSelectorImpl implements GitLabCiJobTokenScopeAllowlistSelector {

    private final Cursor cursor;

    GitLabCiJobTokenScopeAllowlistSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupsAllowlist(
            final Paging paging, final Function<GitLabCiJobTokenScopeAllowlistEntrySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "groupsAllowlist",
                child -> selection.apply(new GitLabCiJobTokenScopeAllowlistEntrySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsAllowlist(
            final Paging paging, final Function<GitLabCiJobTokenScopeAllowlistEntrySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "projectsAllowlist",
                child -> selection.apply(new GitLabCiJobTokenScopeAllowlistEntrySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
