package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDecisionLogDecisionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDecisionLogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetDecisionLogSelectorImpl implements GitLabWorkItemWidgetDecisionLogSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDecisionLogSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> decisions(
            final Paging paging,
            final GitLabWorkItemWidgetDecisionLogDecisionsFilter filter,
            final Function<GitLabWorkItemDecisionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "decisions",
                child -> selection.apply(new GitLabWorkItemDecisionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("states", "[WorkItemDecisionState!]", filter.states(), GitLabWorkItemDecisionState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> decisions(
            final Paging paging, final Function<GitLabWorkItemDecisionSelector, R> selection) {
        return decisions(
                paging,
                GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
