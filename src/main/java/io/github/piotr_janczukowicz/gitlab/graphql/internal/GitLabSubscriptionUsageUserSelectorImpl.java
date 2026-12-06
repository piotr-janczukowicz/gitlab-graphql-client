package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageFlowTypeInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserEventsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserUsedFlowTypesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUsageUserSelectorImpl implements GitLabSubscriptionUsageUserSelector {

    private final Cursor cursor;

    GitLabSubscriptionUsageUserSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R blockedStatus(
            final Function<GitLabSubscriptionUsageBlockedStatusSelector, R> selection) {
        return cursor.object(
                "blockedStatus", child -> selection.apply(new GitLabSubscriptionUsageBlockedStatusSelectorImpl(child)));
    }

    @Override
    public @Nullable String entityType() {
        return cursor.scalar("entityType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> events(
            final Paging paging,
            final GitLabSubscriptionUsageUserEventsFilter filter,
            final Function<GitLabSubscriptionUsageUserEventSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "events",
                child -> selection.apply(new GitLabSubscriptionUsageUserEventSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("flowTypes", "[String]", filter.flowTypes()),
                Argument.of("includeNonBillable", "Boolean", filter.includeNonBillable()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> events(
            final Paging paging, final Function<GitLabSubscriptionUsageUserEventSelector, R> selection) {
        return events(
                paging, GitLabSubscriptionUsageUserEventsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R usage(
            final Function<GitLabSubscriptionUsageUserUsageSelector, R> selection) {
        return cursor.object(
                "usage", child -> selection.apply(new GitLabSubscriptionUsageUserUsageSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> usedFlowTypes(
            final GitLabSubscriptionUsageUserUsedFlowTypesFilter filter,
            final Function<GitLabSubscriptionUsageFlowTypeInfoSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.list(
                "usedFlowTypes",
                child -> selection.apply(new GitLabSubscriptionUsageFlowTypeInfoSelectorImpl(child)),
                Argument.of("includeNonBillable", "Boolean", filter.includeNonBillable()));
    }

    @Override
    public <R extends @Nullable Object> List<R> usedFlowTypes(
            final Function<GitLabSubscriptionUsageFlowTypeInfoSelector, R> selection) {
        return usedFlowTypes(
                GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder.builder().build(), selection);
    }

    @Override
    public String username() {
        return cursor.requiredScalar("username", LeafType.STRING);
    }
}
