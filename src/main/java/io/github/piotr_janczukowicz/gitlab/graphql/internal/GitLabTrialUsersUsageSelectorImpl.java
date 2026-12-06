package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsageUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsersUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsersUsageUsersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsersUsageUsersFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTrialUsersUsageSelectorImpl implements GitLabTrialUsersUsageSelector {

    private final Cursor cursor;

    GitLabTrialUsersUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer totalUsersUsingCredits() {
        return cursor.scalar("totalUsersUsingCredits", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging,
            final GitLabTrialUsersUsageUsersFilter filter,
            final Function<GitLabTrialUsageUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "users",
                child -> selection.apply(new GitLabTrialUsageUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("username", "String", filter.username()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging, final Function<GitLabTrialUsageUserSelector, R> selection) {
        return users(paging, GitLabTrialUsersUsageUsersFilterBuilder.builder().build(), selection);
    }
}
