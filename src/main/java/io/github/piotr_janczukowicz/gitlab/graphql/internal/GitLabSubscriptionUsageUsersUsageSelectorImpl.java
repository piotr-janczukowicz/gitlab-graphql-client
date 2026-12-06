package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUsersUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUsersUsageUsersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUsersUsageUsersFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUsageUsersUsageSelectorImpl implements GitLabSubscriptionUsageUsersUsageSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabSubscriptionUsageUsersUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Deprecated(since = "19.6")
    @Override
    public <R extends @Nullable Object> List<R> dailyUsage(
            final Function<GitLabSubscriptionDailyUsageSelector, R> selection) {
        return cursor.list("dailyUsage", child -> selection.apply(new GitLabSubscriptionDailyUsageSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer totalActiveUsers() {
        return cursor.scalar("totalActiveUsers", LeafType.INT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Integer totalUsersUsingCredits() {
        return cursor.scalar("totalUsersUsingCredits", LeafType.INT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Integer totalUsersUsingMonthlyCommitment() {
        return cursor.scalar("totalUsersUsingMonthlyCommitment", LeafType.INT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Integer totalUsersUsingOverage() {
        return cursor.scalar("totalUsersUsingOverage", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging,
            final GitLabSubscriptionUsageUsersUsageUsersFilter filter,
            final Function<GitLabSubscriptionUsageUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "users",
                child -> selection.apply(new GitLabSubscriptionUsageUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("searchQuery", TYPE_STRING, filter.searchQuery()),
                Argument.of(
                        "sort",
                        "GitlabSubscriptionUsageUserSort",
                        filter.sort(),
                        GitLabSubscriptionUsageUserSort::value),
                Argument.of("username", TYPE_STRING, filter.username()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging, final Function<GitLabSubscriptionUsageUserSelector, R> selection) {
        return users(
                paging,
                GitLabSubscriptionUsageUsersUsageUsersFilterBuilder.builder().build(),
                selection);
    }
}
