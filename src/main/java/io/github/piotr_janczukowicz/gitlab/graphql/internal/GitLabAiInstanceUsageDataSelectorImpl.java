package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageDataAllFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageDataAllFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageDataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiInstanceUsageDataSelectorImpl implements GitLabAiInstanceUsageDataSelector {

    private final Cursor cursor;

    GitLabAiInstanceUsageDataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> all(
            final Paging paging,
            final GitLabAiInstanceUsageDataAllFilter filter,
            final Function<GitLabAiInstanceUsageEventSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "all",
                child -> selection.apply(new GitLabAiInstanceUsageEventSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("startDate", "Date", filter.startDate()),
                Argument.of("endDate", "Date", filter.endDate()),
                Argument.of("events", "[AiUsageEventType!]", filter.events(), GitLabAiUsageEventType::value),
                Argument.of("userIds", "[UserID!]", filter.userIds()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> all(
            final Paging paging, final Function<GitLabAiInstanceUsageEventSelector, R> selection) {
        return all(paging, GitLabAiInstanceUsageDataAllFilterBuilder.builder().build(), selection);
    }
}
