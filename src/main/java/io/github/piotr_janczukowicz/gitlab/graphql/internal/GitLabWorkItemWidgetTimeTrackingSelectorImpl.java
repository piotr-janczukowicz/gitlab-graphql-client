package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTimeTrackingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetTimeTrackingSelectorImpl implements GitLabWorkItemWidgetTimeTrackingSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetTimeTrackingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R humanReadableAttributes(
            final Function<GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelector, R> selection) {
        return cursor.object(
                "humanReadableAttributes",
                child -> selection.apply(
                        new GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer timeEstimate() {
        return cursor.scalar("timeEstimate", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelogs(
            final Paging paging, final Function<GitLabWorkItemTimelogSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "timelogs",
                child -> selection.apply(new GitLabWorkItemTimelogSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer totalTimeSpent() {
        return cursor.scalar("totalTimeSpent", LeafType.INT);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
