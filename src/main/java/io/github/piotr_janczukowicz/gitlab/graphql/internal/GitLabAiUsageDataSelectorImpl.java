package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageDataAllFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageDataAllFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageDataCodeSuggestionEventsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageDataCodeSuggestionEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageDataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeSuggestionEventSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiUsageDataSelectorImpl implements GitLabAiUsageDataSelector {

    private static final String TYPE_DATE = "Date";

    private final Cursor cursor;

    GitLabAiUsageDataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> all(
            final Paging paging,
            final GitLabAiUsageDataAllFilter filter,
            final Function<GitLabAiUsageEventSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "all",
                child -> selection.apply(new GitLabAiUsageEventSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("startDate", TYPE_DATE, filter.startDate()),
                Argument.of("endDate", TYPE_DATE, filter.endDate()),
                Argument.of("events", "[AiUsageEventType!]", filter.events(), GitLabAiUsageEventType::value),
                Argument.of("userIds", "[UserID!]", filter.userIds()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> all(
            final Paging paging, final Function<GitLabAiUsageEventSelector, R> selection) {
        return all(paging, GitLabAiUsageDataAllFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> codeSuggestionEvents(
            final Paging paging,
            final GitLabAiUsageDataCodeSuggestionEventsFilter filter,
            final Function<GitLabCodeSuggestionEventSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "codeSuggestionEvents",
                child -> selection.apply(new GitLabCodeSuggestionEventSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("startDate", TYPE_DATE, filter.startDate()),
                Argument.of("endDate", TYPE_DATE, filter.endDate()),
                Argument.of("events", "[AiUsageEventType!]", filter.events(), GitLabAiUsageEventType::value),
                Argument.of("userIds", "[UserID!]", filter.userIds()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> codeSuggestionEvents(
            final Paging paging, final Function<GitLabCodeSuggestionEventSelector, R> selection) {
        return codeSuggestionEvents(
                paging,
                GitLabAiUsageDataCodeSuggestionEventsFilterBuilder.builder().build(),
                selection);
    }
}
